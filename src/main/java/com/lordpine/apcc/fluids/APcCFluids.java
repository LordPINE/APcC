package com.lordpine.apcc.fluids;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;

public class APcCFluids {

    public static Fluid MoltenMagesteelFluid;
    public static Block MoltenMagesteelBlock;

    public static void preInit() {
        MoltenMagesteelFluid = new Fluid("magesteel_molten");
        FluidRegistry.registerFluid(MoltenMagesteelFluid);
        MoltenMagesteelBlock = BlockFluidAPcC.MoltenMagesteel.create(MoltenMagesteelFluid, Material.lava);
    }    
}
