package com.guilhermeweber.wasteless.activity.helper;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;

/**
 * Ponto único de acesso aos serviços do Firebase usados pelo aplicativo.
 * <p>
 * Cada método cria a instância na primeira chamada e a reutiliza nas seguintes
 * (inicialização preguiçosa). A inicialização do SDK em si é feita automaticamente
 * pelo plugin {@code google-services} a partir do arquivo {@code google-services.json}.
 */
public class ConfigFirebase {
    private static DatabaseReference refFirebase;
    private static FirebaseAuth refAuth;
    private static StorageReference refStorage;

    //retorna a referecia do FirebaseDatabase
    /**
     * @return referência para a raiz do Firebase Realtime Database
     */
    public static DatabaseReference getFirebase() {
        if (refFirebase == null) {
            refFirebase = FirebaseDatabase.getInstance().getReference();
        }
        return refFirebase;
    }

    //retorna a instacia do Firebase Auth
    /**
     * Instância do Firebase Authentication, usada no login, no cadastro, na
     * verificação da sessão e no logout.
     *
     * @return instância compartilhada do {@link FirebaseAuth}
     */
    public static FirebaseAuth getFireAuth() {
        if (refAuth == null) {
            refAuth = FirebaseAuth.getInstance();
        }
        return refAuth;
    }

    //Intancia do FirebaseStorage
    /**
     * @return referência para a raiz do Firebase Storage (imagens de perfil e de produtos)
     */
    public static StorageReference getRefStorage() {
        if (refStorage == null) {
            refStorage = FirebaseStorage.getInstance().getReference();
        }
        return refStorage;
    }
}
