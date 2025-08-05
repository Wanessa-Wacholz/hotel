package com.example.smcliente;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import extra.FuncoesExtra;
import modelDominio.Reserva;

public class ReservaAdapter extends RecyclerView.Adapter<ReservaAdapter.MyViewHolder> {
    private List<Reserva> listaReservas;
    private ReservaAdapter.ReservaOnClickListener reservaOnClickListener;

    public ReservaAdapter(List<Reserva> listaReservas, ReservaAdapter.ReservaOnClickListener reservaOnClickListener) {
        this.listaReservas = listaReservas;
        this.reservaOnClickListener = reservaOnClickListener;
    }

    @Override
    public ReservaAdapter.MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_list_row_reserva, parent, false);

        return new ReservaAdapter.MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(final ReservaAdapter.MyViewHolder holder, final int position) {
        Reserva minhaReserva = listaReservas.get(position);
        FuncoesExtra f = new FuncoesExtra();
        holder.tvDataReserva.setText((CharSequence) f.dataFormatada(minhaReserva.getData()));
        holder.tvTotalReserva.setText(String.valueOf(minhaReserva.getQntdHoras() * minhaReserva.getValorHora()));
        holder.tvHoraReserva.setText(String.valueOf(minhaReserva.getQntdHoras() * minhaReserva.getValorHora()));
        if (reservaOnClickListener != null) {
            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    reservaOnClickListener.onClickReserva(holder.itemView, position);
                }
            });
        }
    }

    @Override
    public int getItemCount() {
        return listaReservas.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        TextView tvHoraReserva, tvDataReserva, tvTotalReserva;

        public MyViewHolder(View itemView) {
            super(itemView);
            tvTotalReserva = (TextView) itemView.findViewById(R.id.tvTotalReserva);
            tvDataReserva = (TextView) itemView.findViewById(R.id.tvDataReserva);
            tvHoraReserva = (TextView) itemView.findViewById(R.id.tvHoraReserva);
        }
    }

    public interface ReservaOnClickListener {
        public void onClickReserva(View view, int position);
    }

}