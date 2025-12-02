public class BinarySearchTree {

    private Node root;//raiz del arbol BST
    //=======================================
    //mETODO PUBLCO PARA INSEERTAR
    //=======================================

    public void insert(int  value){
        //invocacion recursiva ,para saber en donde se coloca el nuevo nodo
        root=insertRecursive(root, value);

    }

    private Node insertRecursive(Node current , int valor){//recibe el nodo para saber donde estamos situados
//caso base, cuando current sea null,entonces aqui se crea un nuevo nodo
if (current==null) {
    return new Node(valor);
    
}
//si el valor a insertaar es menor,entonces vamos al subarbo izquierdo
if (valor<current.value) {
    current.left=insertRecursive(current.left, valor);
    
}
//si el valor a insertar es mayor que el valor actual ,entonces vamos al subarbol derecho
else if (valor>current.value) {
    current.right=insertRecursive(current.right, valor);
} 

//cuando los valores son iguales no se hace nada 
return current;
    }
    public void printOrder(){
printInOrderRecursive(root);
    }
    private void printInOrderRecursive(Node current){
        if (current!=null) {
            //recorrer la parte de la izquierda
            printInOrderRecursive(current.left);
            System.out.print(current.value+" ");
            printInOrderRecursive(current.right);

        }
    }

    
}
