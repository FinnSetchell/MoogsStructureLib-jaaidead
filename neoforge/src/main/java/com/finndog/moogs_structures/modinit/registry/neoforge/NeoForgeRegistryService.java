package com.finndog.moogs_structures.modinit.registry.neoforge;

import com.finndog.moogs_structures.modinit.registry.CustomRegistryLookup;
import com.finndog.moogs_structures.modinit.registry.ResourcefulRegistry;
import com.finndog.moogs_structures.platform.services.IPlatformRegistry;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import org.apache.commons.lang3.tuple.Pair;

import java.util.function.Supplier;

public class NeoForgeRegistryService implements IPlatformRegistry {

    @Override
    public <T> ResourcefulRegistry<T> create(Registry<T> registry, String id) {
        return ResourcefulRegistriesImpl.create(registry, id);
    }

    @Override
    public <T, K extends Registry<T>> Pair<Supplier<CustomRegistryLookup<T>>, ResourcefulRegistry<T>> createCustomRegistryInternal(
            String modId, ResourceKey<K> key, boolean save, boolean sync, boolean allowModification
    ) {
        return ResourcefulRegistriesImpl.createCustomRegistryInternal(modId, key, save, sync, allowModification);
    }
}
