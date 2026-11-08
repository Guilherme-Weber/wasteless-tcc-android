package com.guilhermeweber.wasteless.activity.model;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.NonNull;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.UserProfileChangeRequest;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.Exclude;
import com.google.firebase.database.ValueEventListener;
import com.guilhermeweber.wasteless.activity.activity.AutentificacaoActivity;
import com.guilhermeweber.wasteless.activity.activity.EmpresaActivity;
import com.guilhermeweber.wasteless.activity.activity.HomeActivity;
import com.guilhermeweber.wasteless.activity.helper.ConfigFirebase;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Usuário do aplicativo (cliente ou empresa) e métodos de apoio à sessão.
 * <p>
 * A conta é criada no Firebase Authentication (e-mail e senha) e os dados do perfil
 * são gravados no Realtime Database em {@code usuarios/{uid}}. O campo {@code tipo}
 * define o perfil: {@code "U"} para cliente e {@code "E"} para empresa.
 * A senha só é usada no cadastro e no login; o {@code @Exclude} em
 * {@link #getSenha()} impede que ela seja gravada no banco de dados.
 */
public class Usuario implements Serializable {
    private String id;
    private String urlImagem;
    private String nome;
    private String email;
    private String senha;
    private String tipo;
    private String Telefone;
    private List<Empresa> EmpresasFavoritas;

    public Usuario() {
        EmpresasFavoritas = new ArrayList<Empresa>();
    }

    /**
     * Retorna o usuário da sessão atual do Firebase Authentication.
     *
     * @return o usuário autenticado ou {@code null} se ninguém estiver logado
     */
    public static FirebaseUser getUsuarioAtual() {
        FirebaseAuth usuario = ConfigFirebase.getFireAuth();
        return usuario.getCurrentUser();
    }

    /**
     * Retorna o UID do usuário logado, usado como chave nos nós do Realtime Database.
     * Deve ser chamado apenas quando existe uma sessão ativa.
     *
     * @return UID do usuário autenticado
     */
    public static String getIdUsuario() {
        FirebaseAuth auth = ConfigFirebase.getFireAuth();
        return auth.getCurrentUser().getUid();
    }

    /**
     * Atualiza o nome de exibição ({@code displayName}) no perfil do Firebase
     * Authentication. A atualização é assíncrona; falhas são apenas registradas no log.
     *
     * @param nome novo nome de exibição
     * @return {@code true} se a solicitação foi enviada, {@code false} em caso de exceção
     */
    public static boolean updateUserName(String nome) {
        try {
            FirebaseUser user = getUsuarioAtual();
            UserProfileChangeRequest profile = new UserProfileChangeRequest.Builder().setDisplayName(nome).build();
            user.updateProfile(profile).addOnCompleteListener(new OnCompleteListener<Void>() {
                @Override
                public void onComplete(@NonNull Task<Void> task) {
                    if (!task.isSuccessful()) {
                        Log.d("Perfil", "Erro ao atualizar Nome de perfil.");
                    }
                }
            });
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Lê o perfil do usuário logado em {@code usuarios/{uid}} e abre a tela inicial
     * correspondente ao tipo: {@link EmpresaActivity} para empresas ({@code "E"}) e
     * {@link HomeActivity} para clientes.
     * <p>
     * Se o perfil não existir ou estiver sem tipo (por exemplo, cadastro interrompido),
     * faz o logout e volta para a {@link AutentificacaoActivity}.
     *
     * @param activity activity a partir da qual a próxima tela será aberta
     */
    public static void redirectUser(Activity activity) {

        DatabaseReference userRef = ConfigFirebase.getFirebase().child("usuarios").child(getUsuarioAtual().getUid());
        userRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {

                Usuario usuario = snapshot.getValue(Usuario.class);

                try {
                    String tipoUser = usuario.getTipo();

                    if (tipoUser.equals("E")) {
                        activity.startActivity(new Intent(activity, EmpresaActivity.class));
                    } else {
                        activity.startActivity(new Intent(activity, HomeActivity.class));
                    }

                } catch (Exception e) {
                    FirebaseAuth auth;
                    auth = ConfigFirebase.getFireAuth();
                    auth.signOut();

                    System.out.println(e);

                    System.out.println("Erro no tipo de Usuario deslogando e voltando ao login");

                    activity.startActivity(new Intent(activity, AutentificacaoActivity.class));
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
            }
        });
    }

    /** Grava (ou sobrescreve) os dados do usuário em {@code usuarios/{id}}. */
    public void salvar() {
        DatabaseReference fireRef = ConfigFirebase.getFirebase();
        DatabaseReference usuarios = fireRef.child("usuarios").child(getId());
        usuarios.setValue(this);
    }

    /**
     * Adiciona a empresa aos favoritos ou a remove, se já estiver lá, e salva o usuário.
     *
     * @param empresa empresa a adicionar ou remover
     * @param context contexto usado para exibir a mensagem
     * @return {@code "1"} se a empresa foi removida ou {@code "2"} se foi adicionada
     */
    public String manageEmpresaFavorita(Empresa empresa, Context context) {
        String result;
        if (EmpresasFavoritas.contains(empresa)) {
            EmpresasFavoritas.remove(empresa);
            Toast.makeText(context, "Empresa " + empresa.getNome() + " removida dos favoritos!", Toast.LENGTH_SHORT).show();
            salvar();
            return result = "1";
        } else {
            EmpresasFavoritas.add(empresa);
            Toast.makeText(context, "Empresa " + empresa.getNome() + " adicionada dos favoritos!", Toast.LENGTH_SHORT).show();
            salvar();
            return result = "2";
        }
    }

    public String getUrlImagem() {
        return urlImagem;
    }

    public void setUrlImagem(String urlImagem) {
        this.urlImagem = urlImagem;
    }

    public String getTelefone() {
        return Telefone;
    }

    public void setTelefone(String telefone) {
        Telefone = telefone;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Exclude //não salva a senha no bando de dados por segurança
    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public List<Empresa> getEmpresasFavoritas() {
        return EmpresasFavoritas;
    }

    public void setEmpresasFavoritas(List<Empresa> empresasFavoritas) {
        EmpresasFavoritas = empresasFavoritas;
    }
}
