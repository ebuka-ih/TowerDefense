package org.willum.towerDefense.Towers;

import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;

import java.util.UUID;

public class ZTower implements Tower{
    String name;
    Entity entity;
    TowerType type;
    int x;
    int y;
    int z;

    public ZTower(String name, String display, Location location) {
        this.x = location.getBlockX();
        this.y = location.getBlockX();
        this.z = location.getBlockZ();
    }
    @Override
    public String getName() {
        return "";
    }

    @Override
    public String getDisplayName() {
        return "";
    }

    @Override
    public Entity getEntity() {
        return null;
    }

    @Override
    public String getTower() {
        return "";
    }

    @Override
    public TowerType getTowerType() {
        return null;
    }

    @Override
    public UUID getUUID() {
        return null;
    }


    @Override
    public double getDamage() {
        return 0;
    }

    @Override
    public double getSpeed() {
        return 0;
    }

    @Override
    public int getLevel() {
        return 0;
    }

    @Override
    public int lastAttack() {
        return 0;
    }

    @Override
    public int getCost() {
        return 0;
    }

    @Override
    public int getX() {
        return 0;
    }

    @Override
    public int getY() {
        return 0;
    }

    @Override
    public int getZ() {
        return 0;
    }

    @Override
    public Location getLocation() {
        return null;
    }
}
