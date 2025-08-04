package xyz.earthmessenger.shabi;

import xyz.earthmessenger.shabi.feature.IFeature;
import xyz.earthmessenger.shabi.feature.holdattack.HoldAttack;

import java.util.ArrayList;
import java.util.List;

public class FeatureManager {
    private List<IFeature> features = new ArrayList<>();
    private final HoldAttack holdAttack = new HoldAttack();

    public FeatureManager() {
        features.add(holdAttack);
    }

    public void initialize() {
        for (IFeature feature : features) {
            feature.initialize();
        }
    }

    public void onDoAttack() {
        holdAttack.onDoAttack();
    }
}
