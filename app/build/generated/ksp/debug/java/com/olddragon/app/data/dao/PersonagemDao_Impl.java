package com.olddragon.app.data.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.olddragon.app.data.entity.PersonagemEntity;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class PersonagemDao_Impl implements PersonagemDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<PersonagemEntity> __insertionAdapterOfPersonagemEntity;

  private final EntityDeletionOrUpdateAdapter<PersonagemEntity> __deletionAdapterOfPersonagemEntity;

  private final EntityDeletionOrUpdateAdapter<PersonagemEntity> __updateAdapterOfPersonagemEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeletePersonagemById;

  public PersonagemDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPersonagemEntity = new EntityInsertionAdapter<PersonagemEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `personagens` (`id`,`nome`,`racaNome`,`classeNome`,`forca`,`destreza`,`constituicao`,`inteligencia`,`sabedoria`,`carisma`,`pontosVida`,`classeArmadura`,`baseAtaque`,`movimento`,`dataCriacao`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PersonagemEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getNome());
        statement.bindString(3, entity.getRacaNome());
        statement.bindString(4, entity.getClasseNome());
        statement.bindLong(5, entity.getForca());
        statement.bindLong(6, entity.getDestreza());
        statement.bindLong(7, entity.getConstituicao());
        statement.bindLong(8, entity.getInteligencia());
        statement.bindLong(9, entity.getSabedoria());
        statement.bindLong(10, entity.getCarisma());
        statement.bindLong(11, entity.getPontosVida());
        statement.bindLong(12, entity.getClasseArmadura());
        statement.bindLong(13, entity.getBaseAtaque());
        statement.bindLong(14, entity.getMovimento());
        statement.bindLong(15, entity.getDataCriacao());
      }
    };
    this.__deletionAdapterOfPersonagemEntity = new EntityDeletionOrUpdateAdapter<PersonagemEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `personagens` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PersonagemEntity entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfPersonagemEntity = new EntityDeletionOrUpdateAdapter<PersonagemEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `personagens` SET `id` = ?,`nome` = ?,`racaNome` = ?,`classeNome` = ?,`forca` = ?,`destreza` = ?,`constituicao` = ?,`inteligencia` = ?,`sabedoria` = ?,`carisma` = ?,`pontosVida` = ?,`classeArmadura` = ?,`baseAtaque` = ?,`movimento` = ?,`dataCriacao` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PersonagemEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getNome());
        statement.bindString(3, entity.getRacaNome());
        statement.bindString(4, entity.getClasseNome());
        statement.bindLong(5, entity.getForca());
        statement.bindLong(6, entity.getDestreza());
        statement.bindLong(7, entity.getConstituicao());
        statement.bindLong(8, entity.getInteligencia());
        statement.bindLong(9, entity.getSabedoria());
        statement.bindLong(10, entity.getCarisma());
        statement.bindLong(11, entity.getPontosVida());
        statement.bindLong(12, entity.getClasseArmadura());
        statement.bindLong(13, entity.getBaseAtaque());
        statement.bindLong(14, entity.getMovimento());
        statement.bindLong(15, entity.getDataCriacao());
        statement.bindLong(16, entity.getId());
      }
    };
    this.__preparedStmtOfDeletePersonagemById = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM personagens WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertPersonagem(final PersonagemEntity personagem,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfPersonagemEntity.insertAndReturnId(personagem);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deletePersonagem(final PersonagemEntity personagem,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfPersonagemEntity.handle(personagem);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updatePersonagem(final PersonagemEntity personagem,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfPersonagemEntity.handle(personagem);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deletePersonagemById(final long id, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeletePersonagemById.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, id);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfDeletePersonagemById.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<PersonagemEntity>> getAllPersonagens() {
    final String _sql = "SELECT * FROM personagens ORDER BY dataCriacao DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"personagens"}, new Callable<List<PersonagemEntity>>() {
      @Override
      @NonNull
      public List<PersonagemEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfNome = CursorUtil.getColumnIndexOrThrow(_cursor, "nome");
          final int _cursorIndexOfRacaNome = CursorUtil.getColumnIndexOrThrow(_cursor, "racaNome");
          final int _cursorIndexOfClasseNome = CursorUtil.getColumnIndexOrThrow(_cursor, "classeNome");
          final int _cursorIndexOfForca = CursorUtil.getColumnIndexOrThrow(_cursor, "forca");
          final int _cursorIndexOfDestreza = CursorUtil.getColumnIndexOrThrow(_cursor, "destreza");
          final int _cursorIndexOfConstituicao = CursorUtil.getColumnIndexOrThrow(_cursor, "constituicao");
          final int _cursorIndexOfInteligencia = CursorUtil.getColumnIndexOrThrow(_cursor, "inteligencia");
          final int _cursorIndexOfSabedoria = CursorUtil.getColumnIndexOrThrow(_cursor, "sabedoria");
          final int _cursorIndexOfCarisma = CursorUtil.getColumnIndexOrThrow(_cursor, "carisma");
          final int _cursorIndexOfPontosVida = CursorUtil.getColumnIndexOrThrow(_cursor, "pontosVida");
          final int _cursorIndexOfClasseArmadura = CursorUtil.getColumnIndexOrThrow(_cursor, "classeArmadura");
          final int _cursorIndexOfBaseAtaque = CursorUtil.getColumnIndexOrThrow(_cursor, "baseAtaque");
          final int _cursorIndexOfMovimento = CursorUtil.getColumnIndexOrThrow(_cursor, "movimento");
          final int _cursorIndexOfDataCriacao = CursorUtil.getColumnIndexOrThrow(_cursor, "dataCriacao");
          final List<PersonagemEntity> _result = new ArrayList<PersonagemEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PersonagemEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpNome;
            _tmpNome = _cursor.getString(_cursorIndexOfNome);
            final String _tmpRacaNome;
            _tmpRacaNome = _cursor.getString(_cursorIndexOfRacaNome);
            final String _tmpClasseNome;
            _tmpClasseNome = _cursor.getString(_cursorIndexOfClasseNome);
            final int _tmpForca;
            _tmpForca = _cursor.getInt(_cursorIndexOfForca);
            final int _tmpDestreza;
            _tmpDestreza = _cursor.getInt(_cursorIndexOfDestreza);
            final int _tmpConstituicao;
            _tmpConstituicao = _cursor.getInt(_cursorIndexOfConstituicao);
            final int _tmpInteligencia;
            _tmpInteligencia = _cursor.getInt(_cursorIndexOfInteligencia);
            final int _tmpSabedoria;
            _tmpSabedoria = _cursor.getInt(_cursorIndexOfSabedoria);
            final int _tmpCarisma;
            _tmpCarisma = _cursor.getInt(_cursorIndexOfCarisma);
            final int _tmpPontosVida;
            _tmpPontosVida = _cursor.getInt(_cursorIndexOfPontosVida);
            final int _tmpClasseArmadura;
            _tmpClasseArmadura = _cursor.getInt(_cursorIndexOfClasseArmadura);
            final int _tmpBaseAtaque;
            _tmpBaseAtaque = _cursor.getInt(_cursorIndexOfBaseAtaque);
            final int _tmpMovimento;
            _tmpMovimento = _cursor.getInt(_cursorIndexOfMovimento);
            final long _tmpDataCriacao;
            _tmpDataCriacao = _cursor.getLong(_cursorIndexOfDataCriacao);
            _item = new PersonagemEntity(_tmpId,_tmpNome,_tmpRacaNome,_tmpClasseNome,_tmpForca,_tmpDestreza,_tmpConstituicao,_tmpInteligencia,_tmpSabedoria,_tmpCarisma,_tmpPontosVida,_tmpClasseArmadura,_tmpBaseAtaque,_tmpMovimento,_tmpDataCriacao);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getPersonagemById(final long id,
      final Continuation<? super PersonagemEntity> $completion) {
    final String _sql = "SELECT * FROM personagens WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<PersonagemEntity>() {
      @Override
      @Nullable
      public PersonagemEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfNome = CursorUtil.getColumnIndexOrThrow(_cursor, "nome");
          final int _cursorIndexOfRacaNome = CursorUtil.getColumnIndexOrThrow(_cursor, "racaNome");
          final int _cursorIndexOfClasseNome = CursorUtil.getColumnIndexOrThrow(_cursor, "classeNome");
          final int _cursorIndexOfForca = CursorUtil.getColumnIndexOrThrow(_cursor, "forca");
          final int _cursorIndexOfDestreza = CursorUtil.getColumnIndexOrThrow(_cursor, "destreza");
          final int _cursorIndexOfConstituicao = CursorUtil.getColumnIndexOrThrow(_cursor, "constituicao");
          final int _cursorIndexOfInteligencia = CursorUtil.getColumnIndexOrThrow(_cursor, "inteligencia");
          final int _cursorIndexOfSabedoria = CursorUtil.getColumnIndexOrThrow(_cursor, "sabedoria");
          final int _cursorIndexOfCarisma = CursorUtil.getColumnIndexOrThrow(_cursor, "carisma");
          final int _cursorIndexOfPontosVida = CursorUtil.getColumnIndexOrThrow(_cursor, "pontosVida");
          final int _cursorIndexOfClasseArmadura = CursorUtil.getColumnIndexOrThrow(_cursor, "classeArmadura");
          final int _cursorIndexOfBaseAtaque = CursorUtil.getColumnIndexOrThrow(_cursor, "baseAtaque");
          final int _cursorIndexOfMovimento = CursorUtil.getColumnIndexOrThrow(_cursor, "movimento");
          final int _cursorIndexOfDataCriacao = CursorUtil.getColumnIndexOrThrow(_cursor, "dataCriacao");
          final PersonagemEntity _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpNome;
            _tmpNome = _cursor.getString(_cursorIndexOfNome);
            final String _tmpRacaNome;
            _tmpRacaNome = _cursor.getString(_cursorIndexOfRacaNome);
            final String _tmpClasseNome;
            _tmpClasseNome = _cursor.getString(_cursorIndexOfClasseNome);
            final int _tmpForca;
            _tmpForca = _cursor.getInt(_cursorIndexOfForca);
            final int _tmpDestreza;
            _tmpDestreza = _cursor.getInt(_cursorIndexOfDestreza);
            final int _tmpConstituicao;
            _tmpConstituicao = _cursor.getInt(_cursorIndexOfConstituicao);
            final int _tmpInteligencia;
            _tmpInteligencia = _cursor.getInt(_cursorIndexOfInteligencia);
            final int _tmpSabedoria;
            _tmpSabedoria = _cursor.getInt(_cursorIndexOfSabedoria);
            final int _tmpCarisma;
            _tmpCarisma = _cursor.getInt(_cursorIndexOfCarisma);
            final int _tmpPontosVida;
            _tmpPontosVida = _cursor.getInt(_cursorIndexOfPontosVida);
            final int _tmpClasseArmadura;
            _tmpClasseArmadura = _cursor.getInt(_cursorIndexOfClasseArmadura);
            final int _tmpBaseAtaque;
            _tmpBaseAtaque = _cursor.getInt(_cursorIndexOfBaseAtaque);
            final int _tmpMovimento;
            _tmpMovimento = _cursor.getInt(_cursorIndexOfMovimento);
            final long _tmpDataCriacao;
            _tmpDataCriacao = _cursor.getLong(_cursorIndexOfDataCriacao);
            _result = new PersonagemEntity(_tmpId,_tmpNome,_tmpRacaNome,_tmpClasseNome,_tmpForca,_tmpDestreza,_tmpConstituicao,_tmpInteligencia,_tmpSabedoria,_tmpCarisma,_tmpPontosVida,_tmpClasseArmadura,_tmpBaseAtaque,_tmpMovimento,_tmpDataCriacao);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getPersonagensCount(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM personagens";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final int _tmp;
            _tmp = _cursor.getInt(0);
            _result = _tmp;
          } else {
            _result = 0;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
