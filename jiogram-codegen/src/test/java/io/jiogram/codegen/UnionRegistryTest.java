package io.jiogram.codegen;

import io.jiogram.codegen.UnionRegistry.UnionInfo;
import io.jiogram.codegen.model.ApiSchema;
import io.jiogram.codegen.model.FieldDefinition;
import io.jiogram.codegen.model.TypeDefinition;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

class UnionRegistryTest {

    // ---- get() ----

    @Test
    void chatMember_hasCorrectDiscriminator() {
        UnionInfo info = UnionRegistry.get("ChatMember");
        assertNotNull(info);
        assertEquals("status", info.discriminator());
    }

    @Test
    void chatMember_hasAllSubtypes() {
        UnionInfo info = UnionRegistry.get("ChatMember");
        assertNotNull(info);
        assertEquals(6, info.subtypes().size());
        assertEquals("ChatMemberOwner", info.subtypes().get("creator"));
        assertEquals("ChatMemberAdministrator", info.subtypes().get("administrator"));
        assertEquals("ChatMemberMember", info.subtypes().get("member"));
        assertEquals("ChatMemberRestricted", info.subtypes().get("restricted"));
        assertEquals("ChatMemberLeft", info.subtypes().get("left"));
        assertEquals("ChatMemberBanned", info.subtypes().get("kicked"));
    }

    @Test
    void messageOrigin_hasCorrectDiscriminatorAndSubtypes() {
        UnionInfo info = UnionRegistry.get("MessageOrigin");
        assertNotNull(info);
        assertEquals("type", info.discriminator());
        assertEquals(4, info.subtypes().size());
        assertEquals("MessageOriginUser", info.subtypes().get("user"));
        assertEquals("MessageOriginHiddenUser", info.subtypes().get("hidden_user"));
    }

    @Test
    void unknownType_returnsNull() {
        assertNull(UnionRegistry.get("User"));
        assertNull(UnionRegistry.get("Message"));
        assertNull(UnionRegistry.get("NonExistentType"));
    }

    // ---- isDiscriminatedUnion() ----

    @Test
    void chatMember_isDiscriminatedUnion() {
        assertTrue(UnionRegistry.isDiscriminatedUnion("ChatMember"));
    }

    @Test
    void messageOrigin_isDiscriminatedUnion() {
        assertTrue(UnionRegistry.isDiscriminatedUnion("MessageOrigin"));
    }

    @Test
    void user_isNotDiscriminatedUnion() {
        assertFalse(UnionRegistry.isDiscriminatedUnion("User"));
    }

    @Test
    void message_isNotDiscriminatedUnion() {
        assertFalse(UnionRegistry.isDiscriminatedUnion("Message"));
    }

    // ---- isSubtype() ----

    @Test
    void chatMemberOwner_isSubtype() {
        assertTrue(UnionRegistry.isSubtype("ChatMemberOwner"));
    }

    @Test
    void messageOriginUser_isSubtype() {
        assertTrue(UnionRegistry.isSubtype("MessageOriginUser"));
    }

    @Test
    void chatMember_isNotSubtype() {
        // Parent types are not themselves subtypes
        assertFalse(UnionRegistry.isSubtype("ChatMember"));
    }

    @Test
    void user_isNotSubtype() {
        assertFalse(UnionRegistry.isSubtype("User"));
    }

    // ---- parentOf() ----

    @Test
    void chatMemberOwner_parentIsChatMember() {
        assertEquals("ChatMember", UnionRegistry.parentOf("ChatMemberOwner"));
    }

    @Test
    void chatMemberBanned_parentIsChatMember() {
        assertEquals("ChatMember", UnionRegistry.parentOf("ChatMemberBanned"));
    }

    @Test
    void messageOriginChannel_parentIsMessageOrigin() {
        assertEquals("MessageOrigin", UnionRegistry.parentOf("MessageOriginChannel"));
    }

    @Test
    void user_parentIsNull() {
        assertNull(UnionRegistry.parentOf("User"));
    }

    @Test
    void chatMember_parentIsNull() {
        // Parent types don't have a parent themselves
        assertNull(UnionRegistry.parentOf("ChatMember"));
    }

    // ---- all() ----

    @Test
    void all_returns29Unions() {
        Map<String, UnionInfo> allUnions = UnionRegistry.all();
        assertEquals(29, allUnions.size());
    }

    @Test
    void sharedSubtypes_reportAllParentsInRegistrationOrder() {
        assertEquals("InputMedia", UnionRegistry.parentOf("InputMediaPhoto"));
        assertEquals(List.of("InputMedia", "InputPollMedia", "InputPollOptionMedia"),
                UnionRegistry.parentsOf("InputMediaPhoto"));
        assertEquals(List.of("InputPollMedia", "InputPollOptionMedia"),
                UnionRegistry.parentsOf("InputMediaLocation"));
        assertEquals(List.of("InputPollOptionMedia"),
                UnionRegistry.parentsOf("InputMediaSticker"));
    }

    @Test
    void all_isUnmodifiable() {
        Map<String, UnionInfo> allUnions = UnionRegistry.all();
        assertThrows(UnsupportedOperationException.class, () ->
                allUnions.put("Fake", new UnionInfo("x", Map.of())));
    }

    @Test
    void subtypes_mapIsUnmodifiable() {
        UnionInfo info = UnionRegistry.get("ChatMember");
        assertNotNull(info);
        assertThrows(UnsupportedOperationException.class, () ->
                info.subtypes().put("fake", "FakeType"));
    }

    // ---- Specific unions spot checks ----

    @Test
    void chatBoostSource_usesSourceDiscriminator() {
        UnionInfo info = UnionRegistry.get("ChatBoostSource");
        assertNotNull(info);
        assertEquals("source", info.discriminator());
        assertEquals("ChatBoostSourcePremium", info.subtypes().get("premium"));
    }

    @Test
    void passportElementError_usesSourceDiscriminator() {
        UnionInfo info = UnionRegistry.get("PassportElementError");
        assertNotNull(info);
        assertEquals("source", info.discriminator());
        assertEquals(9, info.subtypes().size());
    }

    @Test
    void inlineQueryResult_hasAllSubtypes() {
        UnionInfo info = UnionRegistry.get("InlineQueryResult");
        assertNotNull(info);
        assertEquals("type", info.discriminator());
        // 12 regular + 7 cached + 1 sticker = 20 subtypes
        assertEquals(20, info.subtypes().size());
        assertEquals("InlineQueryResultArticle", info.subtypes().get("article"));
        assertEquals("InlineQueryResultCachedSticker", info.subtypes().get("sticker"));
        assertEquals("InlineQueryResultCachedPhoto", info.subtypes().get("cached_photo"));
    }

    @Test
    void wireName_mapsCachedInlineResultsToTelegramsTypeValue() {
        assertEquals("photo", UnionRegistry.wireName("InlineQueryResult", "cached_photo"));
        assertEquals("mpeg4_gif", UnionRegistry.wireName("InlineQueryResult", "cached_mpeg4_gif"));
        assertEquals("photo", UnionRegistry.wireName("InlineQueryResult", "photo"));
        assertEquals("cached_x", UnionRegistry.wireName("ChatMember", "cached_x"), "Only InlineQueryResult is remapped");
    }

    @Test
    void transactionPartner_hasAllSubtypes() {
        UnionInfo info = UnionRegistry.get("TransactionPartner");
        assertNotNull(info);
        assertEquals(7, info.subtypes().size());
        assertEquals("TransactionPartnerUser", info.subtypes().get("user"));
        assertEquals("TransactionPartnerOther", info.subtypes().get("other"));
    }

    @Test
    void storyAreaType_hasAllSubtypes() {
        UnionInfo info = UnionRegistry.get("StoryAreaType");
        assertNotNull(info);
        assertEquals(5, info.subtypes().size());
        assertEquals("StoryAreaTypeLocation", info.subtypes().get("location"));
        assertEquals("StoryAreaTypeUniqueGift", info.subtypes().get("unique_gift"));
    }

    @Test
    void maybeInaccessibleMessage_usesDateDiscriminator() {
        UnionInfo info = UnionRegistry.get("MaybeInaccessibleMessage");
        assertNotNull(info);
        assertEquals("date", info.discriminator());
        assertEquals("InaccessibleMessage", info.subtypes().get("0"));
        assertEquals("Message", info.subtypes().get("nonzero"));
    }

    @Test
    void inputMessageContent_hasEmptySubtypes() {
        UnionInfo info = UnionRegistry.get("InputMessageContent");
        assertNotNull(info);
        assertEquals("type", info.discriminator());
        assertTrue(info.subtypes().isEmpty());
    }

    @Test
    void ownedGift_hasCorrectSubtypes() {
        UnionInfo info = UnionRegistry.get("OwnedGift");
        assertNotNull(info);
        assertEquals("type", info.discriminator());
        assertEquals(2, info.subtypes().size());
        assertEquals("OwnedGiftRegular", info.subtypes().get("regular"));
        assertEquals("OwnedGiftUnique", info.subtypes().get("unique"));
    }

    // ---- differencesFrom() ----

    @Test
    void registry_matchesTheRealSchema() throws Exception {
        File schemaFile = realSchemaFile();
        assumeTrue(schemaFile.exists(), "schema/schema.json not found");

        assertEquals(List.of(), UnionRegistry.differencesFrom(SchemaParser.parse(schemaFile)));
    }

    @Test
    void newSubtypeInTheSchema_isReported() {
        ApiSchema schema = schemaWith(
                union("ReactionType", "ReactionTypeEmoji", "ReactionTypeCustomEmoji", "ReactionTypePaid", "ReactionTypeStar"),
                plain("ReactionTypeEmoji"), plain("ReactionTypeCustomEmoji"), plain("ReactionTypePaid"),
                plain("ReactionTypeStar"));

        assertTrue(UnionRegistry.differencesFrom(schema)
                        .contains("ReactionType: subtypes missing from the registry: [ReactionTypeStar]"),
                () -> UnionRegistry.differencesFrom(schema).toString());
    }

    @Test
    void unregisteredUnion_andRemovedSubtype_areReported() {
        ApiSchema schema = schemaWith(
                union("GiftSource", "GiftSourceUser"), plain("GiftSourceUser"),
                union("OwnedGift", "OwnedGiftRegular"), plain("OwnedGiftRegular"));

        List<String> differences = UnionRegistry.differencesFrom(schema);

        assertTrue(differences.contains(
                "GiftSource is a union in the schema but not registered; subtypes: [GiftSourceUser]"), differences::toString);
        assertTrue(differences.contains(
                "OwnedGift: registered subtypes the schema does not list: [OwnedGiftUnique]"), differences::toString);
        // Everything else the registry knows is absent from this small schema.
        assertTrue(differences.contains("ChatMember is registered but is not a union in the schema"), differences::toString);
    }

    private static ApiSchema schemaWith(TypeDefinition... types) {
        return new ApiSchema("test", List.of(types), List.of(), List.of());
    }

    private static TypeDefinition union(String name, String... subtypes) {
        String description = "This object describes something. It can be one of\n - " + String.join("\n - ", subtypes);
        return new TypeDefinition(name, description, List.of(), "types");
    }

    private static TypeDefinition plain(String name) {
        return new TypeDefinition(name, "A type.", List.of(new FieldDefinition("type", "String", true, "")), "types");
    }

    private static File realSchemaFile() {
        File dir = new File(System.getProperty("user.dir"));
        while (dir != null) {
            File candidate = new File(dir, "schema/schema.json");
            if (candidate.exists()) {
                return candidate;
            }
            dir = dir.getParentFile();
        }
        return new File("schema/schema.json");
    }
}
