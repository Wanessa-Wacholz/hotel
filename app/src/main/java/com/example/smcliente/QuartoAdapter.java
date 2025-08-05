package com.example.smcliente;

import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import extra.FuncoesExtra;
import modelDominio.Quarto;

public class QuartoAdapter extends RecyclerView.Adapter<QuartoAdapter.MyViewHolder> {
    private List<Quarto> listaQuarto;
    private QuartoAdapter.QuartoOnClickListener quartoOnClickListener;
    Bitmap imagem;

    public QuartoAdapter(List<Quarto> listaQuartos, QuartoAdapter.QuartoOnClickListener quartoOnClickListener) {
        this.listaQuarto = listaQuartos;
        this.quartoOnClickListener = quartoOnClickListener;
    }

    @Override
    public QuartoAdapter.MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_list_row_quarto, parent, false);

        return new QuartoAdapter.MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(final QuartoAdapter.MyViewHolder holder, final int position) {
        Quarto meuQuarto = listaQuarto.get(position);
        FuncoesExtra f = new FuncoesExtra();
        imagem = f.ByteArraytoBitmap(meuQuarto.getImagem());
        holder.imImagemQuarto.setImageBitmap(imagem);
        holder.tvNumeroQuarto.setText(String.valueOf(meuQuarto.getNumero()));
        holder.tvDescricaoQuarto.setText(meuQuarto.getDescricao());
        holder.tvValorQuarto.setText(String.valueOf(meuQuarto.getValor()));
        /* CUIDADO: .setText() precisa sempre de String. Se for outro tipo de dado, deve ser feita a conversão com o String.valueOf() */

        // clique no item do cliente
        if (quartoOnClickListener != null) {
            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    quartoOnClickListener.onClickQuarto(holder.itemView, position);
                }
            });
        }
    }

    @Override
    public int getItemCount() {
        return listaQuarto.size();
    }


    public class MyViewHolder extends RecyclerView.ViewHolder {
        ImageView imImagemQuarto;
        TextView tvNumeroQuarto, tvDescricaoQuarto, tvValorQuarto;

        public MyViewHolder(View itemView) {
            super(itemView);
            imImagemQuarto = (ImageView) itemView.findViewById(R.id.imImagemQuarto);
            tvNumeroQuarto = (TextView) itemView.findViewById(R.id.tvNumeroQuarto);
            tvDescricaoQuarto = (TextView) itemView.findViewById(R.id.tvDescricaoQuarto);
            tvValorQuarto = (TextView) itemView.findViewById(R.id.tvValorQuarto);
        }
    }

    public interface QuartoOnClickListener {
        public void onClickQuarto(View view, int position);
    }

}


