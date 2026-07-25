// REVIEW DONE
// Not thoroughly checked, would like to see a 100k by 100k overworld test to see if
// biomes in vanilla match biomes in glacier, if a test like that hasn't already been done
// If any mixins also apply to the nether then I'd like a 10k by 10k test in the nether too
// Might do that at some point

/**
 * These optimizations are targeted at improving sampling speed, mostly by reducing sampling when the result is discarded anyway.
 * This disables Lithium's 'mixin.gen.fast_layer_sampling' since it has an even faster Overwrite in ScaleLayerMixin
 */
package me.contaria.glacier.mixin.gen.biome_layers;