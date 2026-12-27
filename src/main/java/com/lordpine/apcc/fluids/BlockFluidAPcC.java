package com.lordpine.apcc.fluids;

import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.Entity;
import net.minecraft.util.DamageSource;
import net.minecraft.util.IIcon;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;
import net.minecraftforge.fluids.BlockFluidClassic;
import net.minecraftforge.fluids.Fluid;

import org.apache.commons.lang3.StringUtils;

import cpw.mods.fml.common.registry.GameRegistry;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

public class BlockFluidAPcC extends BlockFluidClassic {

    public static class MoltenMagesteel extends BlockFluidAPcC {

        protected MoltenMagesteel(Fluid fluid, Material material) {
            super(fluid, material);
        }

        @Override
        public void onEntityCollidedWithBlock(World world, int x, int y, int z, Entity entity) {
            if (!world.isRemote) {
                entity.setFire(50);
                entity.attackEntityFrom(DamageSource.lava, 0.5F);
                super.onEntityCollidedWithBlock(world, x, y, z, entity);
            }
        }

        @Override
        public boolean isFlammable(IBlockAccess world, int x, int y, int z, ForgeDirection face) {
            return true;
        }

        @Override
        public boolean isFireSource(World world, int x, int y, int z, ForgeDirection side) {
            return true;
        }

        @Override
        public int getFireSpreadSpeed(IBlockAccess world, int x, int y, int z, ForgeDirection face) {
            return 60;
        }
    }

    protected Fluid fluid;

    @SideOnly(Side.CLIENT)
    protected IIcon[] icons;

    public BlockFluidAPcC(Fluid fluid, Material material) {
        super(fluid, material);
        this.fluid = fluid;
        setBlockName(fluid.getUnlocalizedName());
    }

    public static BlockFluidAPcC create(Fluid fluid, Material material) {
        BlockFluidAPcC res = new BlockFluidAPcC(fluid, material);
        GameRegistry.registerBlock(res, "block" + StringUtils.capitalize(res.fluidName));
        fluid.setBlock(res);
        return res;
    }

    @Override
    @SideOnly(Side.CLIENT)
    public IIcon getIcon(int side, int meta) {
        return side != 0 && side != 1 ? this.icons[1] : this.icons[0];
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void registerBlockIcons(IIconRegister iconRegister) {
        icons = new IIcon[] { iconRegister.registerIcon("apcc:" + fluidName + "_still"),
            iconRegister.registerIcon("apcc:" + fluidName + "_flow") };

        fluid.setIcons(icons[0], icons[1]);
    }

    @Override
    public boolean canDisplace(IBlockAccess world, int x, int y, int z) {
        if (world.getBlock(x, y, z)
            .getMaterial()
            .isLiquid()) {
            return false;
        }
        return super.canDisplace(world, x, y, z);
    }

    @Override
    public boolean displaceIfPossible(World world, int x, int y, int z) {
        if (world.getBlock(x, y, z)
            .getMaterial()
            .isLiquid()) {
            return false;
        }
        return super.displaceIfPossible(world, x, y, z);
    }

}
