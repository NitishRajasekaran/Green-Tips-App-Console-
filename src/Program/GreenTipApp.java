package Program;


import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

// Base class for all tips
abstract class EcoTip {
    private String message;

    public EcoTip(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public abstract String getCategory();
}

// Tip categories
class RecyclingTip extends EcoTip {
    public RecyclingTip(String message) { super(message); }
    public String getCategory() { return "♻️ Recycling Tip"; }
}

class EnergySavingTip extends EcoTip {
    public EnergySavingTip(String message) { super(message); }
    public String getCategory() { return "💡 Energy Saving Tip"; }
}

class WaterSavingTip extends EcoTip {
    public WaterSavingTip(String message) { super(message); }
    public String getCategory() { return "💧 Water Saving Tip"; }
}

class GreenLifestyleTip extends EcoTip {
    public GreenLifestyleTip(String message) { super(message); }
    public String getCategory() { return "🌿 Green Lifestyle Tip"; }
}

// Main App
public class GreenTipApp {
    private List<EcoTip> tips = new ArrayList<>();
    private Random random = new Random();

    public GreenTipApp() {
        // Add all eco-tips
        tips.add(new RecyclingTip("Separate plastic, glass, and paper before recycling."));
        tips.add(new RecyclingTip("Reuse glass jars instead of throwing them away."));
        tips.add(new RecyclingTip("Avoid single-use plastics whenever possible."));
        tips.add(new RecyclingTip("Compost your kitchen waste instead of sending it to landfill."));
        
        tips.add(new EnergySavingTip("Turn off lights when you leave a room."));
        tips.add(new EnergySavingTip("Unplug chargers when not in use."));
        tips.add(new EnergySavingTip("Use energy-efficient LED bulbs."));
        tips.add(new EnergySavingTip("Open windows instead of using AC when possible."));
        
        tips.add(new WaterSavingTip("Turn off the tap while brushing your teeth."));
        tips.add(new WaterSavingTip("Use a bucket instead of a hose for washing vehicles."));
        tips.add(new WaterSavingTip("Fix leaky taps to save hundreds of liters of water."));
        tips.add(new WaterSavingTip("Collect rainwater for gardening."));
        
        tips.add(new GreenLifestyleTip("Carry a reusable water bottle."));
        tips.add(new GreenLifestyleTip("Plant a tree every year."));
        tips.add(new GreenLifestyleTip("Walk or cycle short distances instead of driving."));
        tips.add(new GreenLifestyleTip("Buy locally grown produce to reduce carbon footprint."));
        tips.add(new GreenLifestyleTip("Use cloth bags instead of plastic bags."));
        tips.add(new GreenLifestyleTip("Avoid fast fashion — donate or repurpose old clothes."));
    }

    // Generate 3 unique random tips and save to file
    public void generateAndSaveTips() {
        List<Integer> usedIndexes = new ArrayList<>();
        int count = 0;

        System.out.println("🌎 Today's Eco Tips 🌎\n");

        try (FileWriter writer = new FileWriter("green_tips.txt", true)) {
            writer.write("\n🌎 Today's Eco Tips 🌎\n\n");

            while (count < 3) {
                int index = random.nextInt(tips.size());
                if (!usedIndexes.contains(index)) {
                    EcoTip tip = tips.get(index);
                    String formattedTip = tip.getCategory() + ": " + tip.getMessage() + "\n\n";
                    System.out.print(formattedTip);
                    writer.write(formattedTip);
                    usedIndexes.add(index);
                    count++;
                }
            }

            System.out.println("✅ Tips saved successfully to 'green_tips.txt'.");
        } catch (IOException e) {
            System.out.println("⚠️ Error saving tips: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        GreenTipApp app = new GreenTipApp();
        app.generateAndSaveTips();
    }
}
