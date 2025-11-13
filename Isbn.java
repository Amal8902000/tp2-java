public final class Isbn {
    private final String value;
    public Isbn(String value) {
        if (value == null || !value.matches("\\d{13}"))
            throw new IllegalArgumentException("ISBN invalide (doit contenir 13 chiffres)");
        this.value = value;
    }

    public String value() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) 
          return true;
        if (!(o instanceof Isbn)) 
          return false;
        Isbn isbn = (Isbn) o;
          return value.equals(isbn.value);
    }

    @Override
    public int hashCode() {
        return value.hashCode();
    }

    @Override
    public String toString() {
        return "ISBN: " + value;
    }
}
