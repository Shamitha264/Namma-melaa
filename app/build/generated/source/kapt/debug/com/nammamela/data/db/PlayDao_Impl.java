package com.nammamela.data.db;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.nammamela.model.Play;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class PlayDao_Impl implements PlayDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Play> __insertionAdapterOfPlay;

  private final EntityDeletionOrUpdateAdapter<Play> __updateAdapterOfPlay;

  private final SharedSQLiteStatement __preparedStmtOfClearTonightFlag;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAll;

  public PlayDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPlay = new EntityInsertionAdapter<Play>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `plays` (`id`,`title`,`language`,`genre`,`showTime`,`duration`,`numberOfActs`,`venue`,`posterUrl`,`isTonight`,`updatedAt`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Play entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getTitle() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getTitle());
        }
        if (entity.getLanguage() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getLanguage());
        }
        if (entity.getGenre() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getGenre());
        }
        if (entity.getShowTime() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getShowTime());
        }
        if (entity.getDuration() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getDuration());
        }
        statement.bindLong(7, entity.getNumberOfActs());
        if (entity.getVenue() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getVenue());
        }
        if (entity.getPosterUrl() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getPosterUrl());
        }
        final int _tmp = entity.isTonight() ? 1 : 0;
        statement.bindLong(10, _tmp);
        statement.bindLong(11, entity.getUpdatedAt());
      }
    };
    this.__updateAdapterOfPlay = new EntityDeletionOrUpdateAdapter<Play>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `plays` SET `id` = ?,`title` = ?,`language` = ?,`genre` = ?,`showTime` = ?,`duration` = ?,`numberOfActs` = ?,`venue` = ?,`posterUrl` = ?,`isTonight` = ?,`updatedAt` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Play entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getTitle() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getTitle());
        }
        if (entity.getLanguage() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getLanguage());
        }
        if (entity.getGenre() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getGenre());
        }
        if (entity.getShowTime() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getShowTime());
        }
        if (entity.getDuration() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getDuration());
        }
        statement.bindLong(7, entity.getNumberOfActs());
        if (entity.getVenue() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getVenue());
        }
        if (entity.getPosterUrl() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getPosterUrl());
        }
        final int _tmp = entity.isTonight() ? 1 : 0;
        statement.bindLong(10, _tmp);
        statement.bindLong(11, entity.getUpdatedAt());
        statement.bindLong(12, entity.getId());
      }
    };
    this.__preparedStmtOfClearTonightFlag = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE plays SET isTonight = 0";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM plays";
        return _query;
      }
    };
  }

  @Override
  public Object insertPlay(final Play play, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfPlay.insert(play);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updatePlay(final Play play, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfPlay.handle(play);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object clearTonightFlag(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfClearTonightFlag.acquire();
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
          __preparedStmtOfClearTonightFlag.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteAll(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAll.acquire();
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
          __preparedStmtOfDeleteAll.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public LiveData<Play> getTonightPlay() {
    final String _sql = "SELECT * FROM plays WHERE isTonight = 1 LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"plays"}, false, new Callable<Play>() {
      @Override
      @Nullable
      public Play call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfLanguage = CursorUtil.getColumnIndexOrThrow(_cursor, "language");
          final int _cursorIndexOfGenre = CursorUtil.getColumnIndexOrThrow(_cursor, "genre");
          final int _cursorIndexOfShowTime = CursorUtil.getColumnIndexOrThrow(_cursor, "showTime");
          final int _cursorIndexOfDuration = CursorUtil.getColumnIndexOrThrow(_cursor, "duration");
          final int _cursorIndexOfNumberOfActs = CursorUtil.getColumnIndexOrThrow(_cursor, "numberOfActs");
          final int _cursorIndexOfVenue = CursorUtil.getColumnIndexOrThrow(_cursor, "venue");
          final int _cursorIndexOfPosterUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "posterUrl");
          final int _cursorIndexOfIsTonight = CursorUtil.getColumnIndexOrThrow(_cursor, "isTonight");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final Play _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpTitle;
            if (_cursor.isNull(_cursorIndexOfTitle)) {
              _tmpTitle = null;
            } else {
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            }
            final String _tmpLanguage;
            if (_cursor.isNull(_cursorIndexOfLanguage)) {
              _tmpLanguage = null;
            } else {
              _tmpLanguage = _cursor.getString(_cursorIndexOfLanguage);
            }
            final String _tmpGenre;
            if (_cursor.isNull(_cursorIndexOfGenre)) {
              _tmpGenre = null;
            } else {
              _tmpGenre = _cursor.getString(_cursorIndexOfGenre);
            }
            final String _tmpShowTime;
            if (_cursor.isNull(_cursorIndexOfShowTime)) {
              _tmpShowTime = null;
            } else {
              _tmpShowTime = _cursor.getString(_cursorIndexOfShowTime);
            }
            final String _tmpDuration;
            if (_cursor.isNull(_cursorIndexOfDuration)) {
              _tmpDuration = null;
            } else {
              _tmpDuration = _cursor.getString(_cursorIndexOfDuration);
            }
            final int _tmpNumberOfActs;
            _tmpNumberOfActs = _cursor.getInt(_cursorIndexOfNumberOfActs);
            final String _tmpVenue;
            if (_cursor.isNull(_cursorIndexOfVenue)) {
              _tmpVenue = null;
            } else {
              _tmpVenue = _cursor.getString(_cursorIndexOfVenue);
            }
            final String _tmpPosterUrl;
            if (_cursor.isNull(_cursorIndexOfPosterUrl)) {
              _tmpPosterUrl = null;
            } else {
              _tmpPosterUrl = _cursor.getString(_cursorIndexOfPosterUrl);
            }
            final boolean _tmpIsTonight;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsTonight);
            _tmpIsTonight = _tmp != 0;
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _result = new Play(_tmpId,_tmpTitle,_tmpLanguage,_tmpGenre,_tmpShowTime,_tmpDuration,_tmpNumberOfActs,_tmpVenue,_tmpPosterUrl,_tmpIsTonight,_tmpUpdatedAt);
          } else {
            _result = null;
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
  public Object getTonightPlaySync(final Continuation<? super Play> $completion) {
    final String _sql = "SELECT * FROM plays WHERE isTonight = 1 LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Play>() {
      @Override
      @Nullable
      public Play call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfLanguage = CursorUtil.getColumnIndexOrThrow(_cursor, "language");
          final int _cursorIndexOfGenre = CursorUtil.getColumnIndexOrThrow(_cursor, "genre");
          final int _cursorIndexOfShowTime = CursorUtil.getColumnIndexOrThrow(_cursor, "showTime");
          final int _cursorIndexOfDuration = CursorUtil.getColumnIndexOrThrow(_cursor, "duration");
          final int _cursorIndexOfNumberOfActs = CursorUtil.getColumnIndexOrThrow(_cursor, "numberOfActs");
          final int _cursorIndexOfVenue = CursorUtil.getColumnIndexOrThrow(_cursor, "venue");
          final int _cursorIndexOfPosterUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "posterUrl");
          final int _cursorIndexOfIsTonight = CursorUtil.getColumnIndexOrThrow(_cursor, "isTonight");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final Play _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpTitle;
            if (_cursor.isNull(_cursorIndexOfTitle)) {
              _tmpTitle = null;
            } else {
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            }
            final String _tmpLanguage;
            if (_cursor.isNull(_cursorIndexOfLanguage)) {
              _tmpLanguage = null;
            } else {
              _tmpLanguage = _cursor.getString(_cursorIndexOfLanguage);
            }
            final String _tmpGenre;
            if (_cursor.isNull(_cursorIndexOfGenre)) {
              _tmpGenre = null;
            } else {
              _tmpGenre = _cursor.getString(_cursorIndexOfGenre);
            }
            final String _tmpShowTime;
            if (_cursor.isNull(_cursorIndexOfShowTime)) {
              _tmpShowTime = null;
            } else {
              _tmpShowTime = _cursor.getString(_cursorIndexOfShowTime);
            }
            final String _tmpDuration;
            if (_cursor.isNull(_cursorIndexOfDuration)) {
              _tmpDuration = null;
            } else {
              _tmpDuration = _cursor.getString(_cursorIndexOfDuration);
            }
            final int _tmpNumberOfActs;
            _tmpNumberOfActs = _cursor.getInt(_cursorIndexOfNumberOfActs);
            final String _tmpVenue;
            if (_cursor.isNull(_cursorIndexOfVenue)) {
              _tmpVenue = null;
            } else {
              _tmpVenue = _cursor.getString(_cursorIndexOfVenue);
            }
            final String _tmpPosterUrl;
            if (_cursor.isNull(_cursorIndexOfPosterUrl)) {
              _tmpPosterUrl = null;
            } else {
              _tmpPosterUrl = _cursor.getString(_cursorIndexOfPosterUrl);
            }
            final boolean _tmpIsTonight;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsTonight);
            _tmpIsTonight = _tmp != 0;
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _result = new Play(_tmpId,_tmpTitle,_tmpLanguage,_tmpGenre,_tmpShowTime,_tmpDuration,_tmpNumberOfActs,_tmpVenue,_tmpPosterUrl,_tmpIsTonight,_tmpUpdatedAt);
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

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
