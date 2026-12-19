package dev.bigduckie.simpleserverrules.data;

import dev.bigduckie.simpleserverrules.SimpleServerRules;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Saves each player's agreed rules content hash in the overworld.
 */
public final class SavedAgreementData extends SavedData {
    private final Map<UUID, String> agreementMap = new HashMap<>();

    public void setAgreement(UUID uuid, String agreement) {
        agreementMap.put(uuid, agreement);
        setDirty();
    }

    public boolean hadAgreed(UUID uuid, String agreement) {
        return agreement.equals(agreementMap.get(uuid));
    }

    private static final Factory<SavedAgreementData> TYPE =
            new Factory<>(SavedAgreementData::new, SavedAgreementData::read, null);

    @Override
    public @NotNull CompoundTag save(CompoundTag tag, HolderLookup.Provider provider) {
        agreementMap.forEach((uuid, agreementHash) -> tag.putString(uuid.toString(), agreementHash));
        return tag;
    }

    public static SavedAgreementData read(CompoundTag tag, HolderLookup.Provider provider) {
        SavedAgreementData state = new SavedAgreementData();
        tag.getAllKeys().forEach(key -> state.agreementMap.put(UUID.fromString(key), tag.getString(key)));
        return state;
    }

    public static SavedAgreementData load(ServerLevel level) {
        return level.getDataStorage().computeIfAbsent(TYPE, SimpleServerRules.MOD_ID);
    }
}
