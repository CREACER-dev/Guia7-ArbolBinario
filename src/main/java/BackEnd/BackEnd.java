package BackEnd;

import ArbolBinario.ArbolBinario;

public class BackEnd {
    
    private ArbolBinario<Character> letras;
    private ArbolBinario<Integer> numeros;
    
    public BackEnd() {
        letras = new ArbolBinario<>();
        numeros = new ArbolBinario<>();
    }
    
    public void setLetras(Character dato) {
        letras.insert(dato);
    }
    
    public void setNumeros(Integer dato) {
        numeros.insert(dato);
    }
    
    public ArbolBinario<Character> getLetras() {
        return letras;
    }
    
    public ArbolBinario<Integer> getNumeros() {
        return numeros;
    }
}
