package dev.ferrand.chunky.octree;

import dev.ferrand.chunky.octree.implementations.*;
import se.llbit.chunky.Plugin;
import se.llbit.chunky.main.Chunky;

public class OctreePluginHeadless implements Plugin {
    @Override
    public void attach(Chunky chunky) {
        DiskOctree.initImplementation();
        GcPackedOctree.initImplementation();
        StatsOctree.initImplementation();
        SmallLeafOctree.initImplementation();
        DictionaryOctree.initImplementation();
        SmallDAGTree.initImplementation();
    }
}
