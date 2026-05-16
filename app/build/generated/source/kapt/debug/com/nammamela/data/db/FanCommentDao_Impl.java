package com.nammamela.data.db;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.nammamela.model.FanComment;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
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

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class FanCommentDao_Impl implements FanCommentDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<FanComment> __insertionAdapterOfFanComment;

  private final SharedSQLiteStatement __preparedStmtOfIncrementClaps;

  private final SharedSQLiteStatement __preparedStmtOfDeleteComment;

  public FanCommentDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfFanComment = new EntityInsertionAdapter<FanComment>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `fan_comments` (`id`,`fanName`,`comment`,`claps`,`postedAt`) VALUES (nullif(?, 0),?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final FanComment entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getFanName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getFanName());
        }
        if (entity.getComment() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getComment());
        }
        statement.bindLong(4, entity.getClaps());
        statement.bindLong(5, entity.getPostedAt());
      }
    };
    this.__preparedStmtOfIncrementClaps = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE fan_comments SET claps = claps + 1 WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteComment = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM fan_comments WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertComment(final FanComment comment,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfFanComment.insert(comment);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object incrementClaps(final int commentId, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfIncrementClaps.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, commentId);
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
          __preparedStmtOfIncrementClaps.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteComment(final int commentId, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteComment.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, commentId);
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
          __preparedStmtOfDeleteComment.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public LiveData<List<FanComment>> getAllComments() {
    final String _sql = "SELECT * FROM fan_comments ORDER BY postedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"fan_comments"}, false, new Callable<List<FanComment>>() {
      @Override
      @Nullable
      public List<FanComment> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfFanName = CursorUtil.getColumnIndexOrThrow(_cursor, "fanName");
          final int _cursorIndexOfComment = CursorUtil.getColumnIndexOrThrow(_cursor, "comment");
          final int _cursorIndexOfClaps = CursorUtil.getColumnIndexOrThrow(_cursor, "claps");
          final int _cursorIndexOfPostedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "postedAt");
          final List<FanComment> _result = new ArrayList<FanComment>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final FanComment _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpFanName;
            if (_cursor.isNull(_cursorIndexOfFanName)) {
              _tmpFanName = null;
            } else {
              _tmpFanName = _cursor.getString(_cursorIndexOfFanName);
            }
            final String _tmpComment;
            if (_cursor.isNull(_cursorIndexOfComment)) {
              _tmpComment = null;
            } else {
              _tmpComment = _cursor.getString(_cursorIndexOfComment);
            }
            final int _tmpClaps;
            _tmpClaps = _cursor.getInt(_cursorIndexOfClaps);
            final long _tmpPostedAt;
            _tmpPostedAt = _cursor.getLong(_cursorIndexOfPostedAt);
            _item = new FanComment(_tmpId,_tmpFanName,_tmpComment,_tmpClaps,_tmpPostedAt);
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
  public Object getCount(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM fan_comments";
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
            final Integer _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getInt(0);
            }
            _result = _tmp;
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
