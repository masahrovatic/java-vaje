public class Miza {

    private String material;
    private int noge;
    private boolean zasedena;

    public Miza(String material, int noge, boolean zasedena) {
        if (material == null || material.trim().isEmpty()) {
            throw new IllegalArgumentException("Material ne sme biti prazen.");
        }
        if (noge <= 0) {
            throw new IllegalArgumentException("Miza mora imeti vsaj eno nogo.");
        }

        this.material = material;
        this.noge = noge;
        this.zasedena = zasedena;
    }

    public String getMaterial() {
        return material;
    }

    public int getNoge() {
        return noge;
    }

    public boolean isZasedena() {
        return zasedena;
    }

    @Override
    public String toString() {
        return material + " | " + noge + " | " + zasedena;
    }
}