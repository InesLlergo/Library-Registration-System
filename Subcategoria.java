public enum Subcategoria {
    NOVELA(Categoria.ficcion), PROGRAMACION(Categoria.tecnologia), GENERAL(Categoria.otro);
    private Categoria principal;
    Subcategoria(Categoria c) { this.principal = c; }
}