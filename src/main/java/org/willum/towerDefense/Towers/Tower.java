package org.willum.towerDefense.Towers;

import org.bukkit.Location;
import org.bukkit.entity.Entity;

import java.util.UUID;

public interface Tower {

    String getName();
    String getDisplayName();
    Entity getEntity();
    String getTower();
    TowerType getTowerType();
    UUID getUUID();
    double getDamage();
    double getSpeed();
    int getLevel();
    int lastAttack();
    int getCost();
    int getX();
    int getY();
    int getZ();
    Location getLocation();
}
