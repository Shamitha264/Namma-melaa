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
import com.nammamela.model.Seat;
import com.nammamela.model.SeatStatus;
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
public final class SeatDao_Impl implements SeatDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Seat> __insertionAdapterOfSeat;

  private final Converters __converters = new Converters();

  private final EntityDeletionOrUpdateAdapter<Seat> __updateAdapterOfSeat;

  private final SharedSQLiteStatement __preparedStmtOfUpdateSeatStatus;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAll;

  public SeatDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfSeat = new EntityInsertionAdapter<Seat>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR IGNORE INTO `seats` (`seatId`,`rowLabel`,`seatNumber`,`sectionType`,`status`,`bookedByName`,`bookedAt`) VALUES (?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Seat entity) {
        if (entity.getSeatId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getSeatId());
        }
        if (entity.getRowLabel() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getRowLabel());
        }
        statement.bindLong(3, entity.getSeatNumber());
        if (entity.getSectionType() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getSectionType());
        }
        final String _tmp = __converters.fromSeatStatus(entity.getStatus());
        if (_tmp == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, _tmp);
        }
        if (entity.getBookedByName() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getBookedByName());
        }
        statement.bindLong(7, entity.getBookedAt());
      }
    };
    this.__updateAdapterOfSeat = new EntityDeletionOrUpdateAdapter<Seat>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `seats` SET `seatId` = ?,`rowLabel` = ?,`seatNumber` = ?,`sectionType` = ?,`status` = ?,`bookedByName` = ?,`bookedAt` = ? WHERE `seatId` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Seat entity) {
        if (entity.getSeatId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getSeatId());
        }
        if (entity.getRowLabel() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getRowLabel());
        }
        statement.bindLong(3, entity.getSeatNumber());
        if (entity.getSectionType() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getSectionType());
        }
        final String _tmp = __converters.fromSeatStatus(entity.getStatus());
        if (_tmp == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, _tmp);
        }
        if (entity.getBookedByName() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getBookedByName());
        }
        statement.bindLong(7, entity.getBookedAt());
        if (entity.getSeatId() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getSeatId());
        }
      }
    };
    this.__preparedStmtOfUpdateSeatStatus = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE seats SET status = ?, bookedByName = ?, bookedAt = ? WHERE seatId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM seats";
        return _query;
      }
    };
  }

  @Override
  public Object insertSeat(final Seat seat, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfSeat.insert(seat);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertAllSeats(final List<Seat> seats,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfSeat.insert(seats);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateSeat(final Seat seat, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfSeat.handle(seat);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateSeatStatus(final String seatId, final SeatStatus status, final String name,
      final long time, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateSeatStatus.acquire();
        int _argIndex = 1;
        final String _tmp = __converters.fromSeatStatus(status);
        if (_tmp == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, _tmp);
        }
        _argIndex = 2;
        if (name == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, name);
        }
        _argIndex = 3;
        _stmt.bindLong(_argIndex, time);
        _argIndex = 4;
        if (seatId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, seatId);
        }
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
          __preparedStmtOfUpdateSeatStatus.release(_stmt);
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
  public LiveData<List<Seat>> getAllSeats() {
    final String _sql = "SELECT * FROM seats ORDER BY sectionType, rowLabel, seatNumber";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"seats"}, false, new Callable<List<Seat>>() {
      @Override
      @Nullable
      public List<Seat> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfSeatId = CursorUtil.getColumnIndexOrThrow(_cursor, "seatId");
          final int _cursorIndexOfRowLabel = CursorUtil.getColumnIndexOrThrow(_cursor, "rowLabel");
          final int _cursorIndexOfSeatNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "seatNumber");
          final int _cursorIndexOfSectionType = CursorUtil.getColumnIndexOrThrow(_cursor, "sectionType");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfBookedByName = CursorUtil.getColumnIndexOrThrow(_cursor, "bookedByName");
          final int _cursorIndexOfBookedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "bookedAt");
          final List<Seat> _result = new ArrayList<Seat>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Seat _item;
            final String _tmpSeatId;
            if (_cursor.isNull(_cursorIndexOfSeatId)) {
              _tmpSeatId = null;
            } else {
              _tmpSeatId = _cursor.getString(_cursorIndexOfSeatId);
            }
            final String _tmpRowLabel;
            if (_cursor.isNull(_cursorIndexOfRowLabel)) {
              _tmpRowLabel = null;
            } else {
              _tmpRowLabel = _cursor.getString(_cursorIndexOfRowLabel);
            }
            final int _tmpSeatNumber;
            _tmpSeatNumber = _cursor.getInt(_cursorIndexOfSeatNumber);
            final String _tmpSectionType;
            if (_cursor.isNull(_cursorIndexOfSectionType)) {
              _tmpSectionType = null;
            } else {
              _tmpSectionType = _cursor.getString(_cursorIndexOfSectionType);
            }
            final SeatStatus _tmpStatus;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfStatus);
            }
            _tmpStatus = __converters.toSeatStatus(_tmp);
            final String _tmpBookedByName;
            if (_cursor.isNull(_cursorIndexOfBookedByName)) {
              _tmpBookedByName = null;
            } else {
              _tmpBookedByName = _cursor.getString(_cursorIndexOfBookedByName);
            }
            final long _tmpBookedAt;
            _tmpBookedAt = _cursor.getLong(_cursorIndexOfBookedAt);
            _item = new Seat(_tmpSeatId,_tmpRowLabel,_tmpSeatNumber,_tmpSectionType,_tmpStatus,_tmpBookedByName,_tmpBookedAt);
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
  public Object getAllSeatsSync(final Continuation<? super List<Seat>> $completion) {
    final String _sql = "SELECT * FROM seats ORDER BY sectionType, rowLabel, seatNumber";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<Seat>>() {
      @Override
      @NonNull
      public List<Seat> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfSeatId = CursorUtil.getColumnIndexOrThrow(_cursor, "seatId");
          final int _cursorIndexOfRowLabel = CursorUtil.getColumnIndexOrThrow(_cursor, "rowLabel");
          final int _cursorIndexOfSeatNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "seatNumber");
          final int _cursorIndexOfSectionType = CursorUtil.getColumnIndexOrThrow(_cursor, "sectionType");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfBookedByName = CursorUtil.getColumnIndexOrThrow(_cursor, "bookedByName");
          final int _cursorIndexOfBookedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "bookedAt");
          final List<Seat> _result = new ArrayList<Seat>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Seat _item;
            final String _tmpSeatId;
            if (_cursor.isNull(_cursorIndexOfSeatId)) {
              _tmpSeatId = null;
            } else {
              _tmpSeatId = _cursor.getString(_cursorIndexOfSeatId);
            }
            final String _tmpRowLabel;
            if (_cursor.isNull(_cursorIndexOfRowLabel)) {
              _tmpRowLabel = null;
            } else {
              _tmpRowLabel = _cursor.getString(_cursorIndexOfRowLabel);
            }
            final int _tmpSeatNumber;
            _tmpSeatNumber = _cursor.getInt(_cursorIndexOfSeatNumber);
            final String _tmpSectionType;
            if (_cursor.isNull(_cursorIndexOfSectionType)) {
              _tmpSectionType = null;
            } else {
              _tmpSectionType = _cursor.getString(_cursorIndexOfSectionType);
            }
            final SeatStatus _tmpStatus;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfStatus);
            }
            _tmpStatus = __converters.toSeatStatus(_tmp);
            final String _tmpBookedByName;
            if (_cursor.isNull(_cursorIndexOfBookedByName)) {
              _tmpBookedByName = null;
            } else {
              _tmpBookedByName = _cursor.getString(_cursorIndexOfBookedByName);
            }
            final long _tmpBookedAt;
            _tmpBookedAt = _cursor.getLong(_cursorIndexOfBookedAt);
            _item = new Seat(_tmpSeatId,_tmpRowLabel,_tmpSeatNumber,_tmpSectionType,_tmpStatus,_tmpBookedByName,_tmpBookedAt);
            _result.add(_item);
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
  public LiveData<List<Seat>> getSeatsByRow(final String row) {
    final String _sql = "SELECT * FROM seats WHERE rowLabel = ? ORDER BY seatNumber";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (row == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, row);
    }
    return __db.getInvalidationTracker().createLiveData(new String[] {"seats"}, false, new Callable<List<Seat>>() {
      @Override
      @Nullable
      public List<Seat> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfSeatId = CursorUtil.getColumnIndexOrThrow(_cursor, "seatId");
          final int _cursorIndexOfRowLabel = CursorUtil.getColumnIndexOrThrow(_cursor, "rowLabel");
          final int _cursorIndexOfSeatNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "seatNumber");
          final int _cursorIndexOfSectionType = CursorUtil.getColumnIndexOrThrow(_cursor, "sectionType");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfBookedByName = CursorUtil.getColumnIndexOrThrow(_cursor, "bookedByName");
          final int _cursorIndexOfBookedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "bookedAt");
          final List<Seat> _result = new ArrayList<Seat>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Seat _item;
            final String _tmpSeatId;
            if (_cursor.isNull(_cursorIndexOfSeatId)) {
              _tmpSeatId = null;
            } else {
              _tmpSeatId = _cursor.getString(_cursorIndexOfSeatId);
            }
            final String _tmpRowLabel;
            if (_cursor.isNull(_cursorIndexOfRowLabel)) {
              _tmpRowLabel = null;
            } else {
              _tmpRowLabel = _cursor.getString(_cursorIndexOfRowLabel);
            }
            final int _tmpSeatNumber;
            _tmpSeatNumber = _cursor.getInt(_cursorIndexOfSeatNumber);
            final String _tmpSectionType;
            if (_cursor.isNull(_cursorIndexOfSectionType)) {
              _tmpSectionType = null;
            } else {
              _tmpSectionType = _cursor.getString(_cursorIndexOfSectionType);
            }
            final SeatStatus _tmpStatus;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfStatus);
            }
            _tmpStatus = __converters.toSeatStatus(_tmp);
            final String _tmpBookedByName;
            if (_cursor.isNull(_cursorIndexOfBookedByName)) {
              _tmpBookedByName = null;
            } else {
              _tmpBookedByName = _cursor.getString(_cursorIndexOfBookedByName);
            }
            final long _tmpBookedAt;
            _tmpBookedAt = _cursor.getLong(_cursorIndexOfBookedAt);
            _item = new Seat(_tmpSeatId,_tmpRowLabel,_tmpSeatNumber,_tmpSectionType,_tmpStatus,_tmpBookedByName,_tmpBookedAt);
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
  public LiveData<Integer> getAvailableCount() {
    final String _sql = "SELECT COUNT(*) FROM seats WHERE status = 'AVAILABLE'";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"seats"}, false, new Callable<Integer>() {
      @Override
      @Nullable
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
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public LiveData<Integer> getBookedCount() {
    final String _sql = "SELECT COUNT(*) FROM seats WHERE status = 'BOOKED'";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"seats"}, false, new Callable<Integer>() {
      @Override
      @Nullable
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
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public LiveData<Integer> getTotalCount() {
    final String _sql = "SELECT COUNT(*) FROM seats";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"seats"}, false, new Callable<Integer>() {
      @Override
      @Nullable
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
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getSeatCount(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM seats";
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
