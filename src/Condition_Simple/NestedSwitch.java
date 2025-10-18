package Condition_Simple;

public class NestedSwitch {
    public String getSelection(int Category, int Choice) {
        // pemilihan makanan atau minuman
        switch (Category) {
            case 1: // Drink
                // untuk memilih minuman apa
                switch (Choice) {
                    case 1:
                        return Category + ", You selected: Tea";
                    case 2:
                        return Category + ", You selected: Coffee";
                    default:
                        return Category + ", Invalid drink choice";
                }
            case 2:
                // untuk memilih makanan apa
                switch (Choice) {
                    case 1:
                        return Category + ", You selected: Pizza";
                    case 2:
                        return Category + ", You selected: Burger";
                    default:
                        return Category + ", Invalid food choice";
                }
            default:
                return Category + ", Invalid category";
        }
    }

}
