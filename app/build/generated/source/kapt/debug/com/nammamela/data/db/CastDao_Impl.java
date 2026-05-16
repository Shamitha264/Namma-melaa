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
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.nammamela.model.CastMember;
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
public final class CastDao_Impl implements CastDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<CastMember> __insertionAdapterOfCastMember;

  private final EntityDeletionOrUpdateAdapter<CastMember> __updateAdapterOfCastMember;

  public CastDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfCastMember = new EntityInsertionAdapter<CastMember>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR IGNORE INTO `cast_members` (`id`,`name`,`role`,`roleType`,`experience`,`photoUrl`,`actsAppearing`,`bio`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CastMember entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getName());
        }
        if (entity.getRole() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getRole());
        }
        if (entity.getRoleType() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getRoleType());
        }
        if (entity.getExperience() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getExperience());
        }
        if (entity.getPhotoUrl() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getPhotoUrl());
        }
        if (entity.getActsAppearing() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getActsAppearing());
        }
        if (entity.getBio() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getBio());
        }
      }
    };
    this.__updateAdapterOfCastMember = new EntityDeletionOrUpdateAdapter<CastMember>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `cast_members` SET `id` = ?,`name` = ?,`role` = ?,`roleType` = ?,`experience` = ?,`photoUrl` = ?,`actsAppearing` = ?,`bio` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CastMember entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getName());
        }
        if (entity.getRole() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getRole());
        }
        if (entity.getRoleType() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getRoleType());
        }
        if (entity.getExperience() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getExperience());
        }
        if (entity.getPhotoUrl() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getPhotoUrl());
        }
        if (entity.getActsAppearing() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getActsAppearing());
        }
        if (entity.getBio() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getBio());
        }
        statement.bindLong(9, entity.getId());
      }
    };
  }

  @Override
  public Object insertCastMember(final CastMember member,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfCastMember.insert(member);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertAllCast(final List<CastMember> members,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfCastMember.insert(members);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateCastMember(final CastMember member,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfCastMember.handle(member);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public LiveData<List<CastMember>> getAllCast() {
    final String _sql = "SELECT * FROM cast_members ORDER BY CASE roleType WHEN 'lead' THEN 1 WHEN 'comedian' THEN 2 WHEN 'singer' THEN 3 ELSE 4 END";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"cast_members"}, false, new Callable<List<CastMember>>() {
      @Override
      @Nullable
      public List<CastMember> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfRole = CursorUtil.getColumnIndexOrThrow(_cursor, "role");
          final int _cursorIndexOfRoleType = CursorUtil.getColumnIndexOrThrow(_cursor, "roleType");
          final int _cursorIndexOfExperience = CursorUtil.getColumnIndexOrThrow(_cursor, "experience");
          final int _cursorIndexOfPhotoUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "photoUrl");
          final int _cursorIndexOfActsAppearing = CursorUtil.getColumnIndexOrThrow(_cursor, "actsAppearing");
          final int _cursorIndexOfBio = CursorUtil.getColumnIndexOrThrow(_cursor, "bio");
          final List<CastMember> _result = new ArrayList<CastMember>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CastMember _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final String _tmpRole;
            if (_cursor.isNull(_cursorIndexOfRole)) {
              _tmpRole = null;
            } else {
              _tmpRole = _cursor.getString(_cursorIndexOfRole);
            }
            final String _tmpRoleType;
            if (_cursor.isNull(_cursorIndexOfRoleType)) {
              _tmpRoleType = null;
            } else {
              _tmpRoleType = _cursor.getString(_cursorIndexOfRoleType);
            }
            final String _tmpExperience;
            if (_cursor.isNull(_cursorIndexOfExperience)) {
              _tmpExperience = null;
            } else {
              _tmpExperience = _cursor.getString(_cursorIndexOfExperience);
            }
            final String _tmpPhotoUrl;
            if (_cursor.isNull(_cursorIndexOfPhotoUrl)) {
              _tmpPhotoUrl = null;
            } else {
              _tmpPhotoUrl = _cursor.getString(_cursorIndexOfPhotoUrl);
            }
            final String _tmpActsAppearing;
            if (_cursor.isNull(_cursorIndexOfActsAppearing)) {
              _tmpActsAppearing = null;
            } else {
              _tmpActsAppearing = _cursor.getString(_cursorIndexOfActsAppearing);
            }
            final String _tmpBio;
            if (_cursor.isNull(_cursorIndexOfBio)) {
              _tmpBio = null;
            } else {
              _tmpBio = _cursor.getString(_cursorIndexOfBio);
            }
            _item = new CastMember(_tmpId,_tmpName,_tmpRole,_tmpRoleType,_tmpExperience,_tmpPhotoUrl,_tmpActsAppearing,_tmpBio);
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
  public LiveData<List<CastMember>> getMainCast() {
    final String _sql = "SELECT * FROM cast_members WHERE roleType IN ('lead','comedian','singer')";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"cast_members"}, false, new Callable<List<CastMember>>() {
      @Override
      @Nullable
      public List<CastMember> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfRole = CursorUtil.getColumnIndexOrThrow(_cursor, "role");
          final int _cursorIndexOfRoleType = CursorUtil.getColumnIndexOrThrow(_cursor, "roleType");
          final int _cursorIndexOfExperience = CursorUtil.getColumnIndexOrThrow(_cursor, "experience");
          final int _cursorIndexOfPhotoUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "photoUrl");
          final int _cursorIndexOfActsAppearing = CursorUtil.getColumnIndexOrThrow(_cursor, "actsAppearing");
          final int _cursorIndexOfBio = CursorUtil.getColumnIndexOrThrow(_cursor, "bio");
          final List<CastMember> _result = new ArrayList<CastMember>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CastMember _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final String _tmpRole;
            if (_cursor.isNull(_cursorIndexOfRole)) {
              _tmpRole = null;
            } else {
              _tmpRole = _cursor.getString(_cursorIndexOfRole);
            }
            final String _tmpRoleType;
            if (_cursor.isNull(_cursorIndexOfRoleType)) {
              _tmpRoleType = null;
            } else {
              _tmpRoleType = _cursor.getString(_cursorIndexOfRoleType);
            }
            final String _tmpExperience;
            if (_cursor.isNull(_cursorIndexOfExperience)) {
              _tmpExperience = null;
            } else {
              _tmpExperience = _cursor.getString(_cursorIndexOfExperience);
            }
            final String _tmpPhotoUrl;
            if (_cursor.isNull(_cursorIndexOfPhotoUrl)) {
              _tmpPhotoUrl = null;
            } else {
              _tmpPhotoUrl = _cursor.getString(_cursorIndexOfPhotoUrl);
            }
            final String _tmpActsAppearing;
            if (_cursor.isNull(_cursorIndexOfActsAppearing)) {
              _tmpActsAppearing = null;
            } else {
              _tmpActsAppearing = _cursor.getString(_cursorIndexOfActsAppearing);
            }
            final String _tmpBio;
            if (_cursor.isNull(_cursorIndexOfBio)) {
              _tmpBio = null;
            } else {
              _tmpBio = _cursor.getString(_cursorIndexOfBio);
            }
            _item = new CastMember(_tmpId,_tmpName,_tmpRole,_tmpRoleType,_tmpExperience,_tmpPhotoUrl,_tmpActsAppearing,_tmpBio);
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
  public LiveData<List<CastMember>> getSupportCast() {
    final String _sql = "SELECT * FROM cast_members WHERE roleType = 'support'";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"cast_members"}, false, new Callable<List<CastMember>>() {
      @Override
      @Nullable
      public List<CastMember> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfRole = CursorUtil.getColumnIndexOrThrow(_cursor, "role");
          final int _cursorIndexOfRoleType = CursorUtil.getColumnIndexOrThrow(_cursor, "roleType");
          final int _cursorIndexOfExperience = CursorUtil.getColumnIndexOrThrow(_cursor, "experience");
          final int _cursorIndexOfPhotoUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "photoUrl");
          final int _cursorIndexOfActsAppearing = CursorUtil.getColumnIndexOrThrow(_cursor, "actsAppearing");
          final int _cursorIndexOfBio = CursorUtil.getColumnIndexOrThrow(_cursor, "bio");
          final List<CastMember> _result = new ArrayList<CastMember>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CastMember _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final String _tmpRole;
            if (_cursor.isNull(_cursorIndexOfRole)) {
              _tmpRole = null;
            } else {
              _tmpRole = _cursor.getString(_cursorIndexOfRole);
            }
            final String _tmpRoleType;
            if (_cursor.isNull(_cursorIndexOfRoleType)) {
              _tmpRoleType = null;
            } else {
              _tmpRoleType = _cursor.getString(_cursorIndexOfRoleType);
            }
            final String _tmpExperience;
            if (_cursor.isNull(_cursorIndexOfExperience)) {
              _tmpExperience = null;
            } else {
              _tmpExperience = _cursor.getString(_cursorIndexOfExperience);
            }
            final String _tmpPhotoUrl;
            if (_cursor.isNull(_cursorIndexOfPhotoUrl)) {
              _tmpPhotoUrl = null;
            } else {
              _tmpPhotoUrl = _cursor.getString(_cursorIndexOfPhotoUrl);
            }
            final String _tmpActsAppearing;
            if (_cursor.isNull(_cursorIndexOfActsAppearing)) {
              _tmpActsAppearing = null;
            } else {
              _tmpActsAppearing = _cursor.getString(_cursorIndexOfActsAppearing);
            }
            final String _tmpBio;
            if (_cursor.isNull(_cursorIndexOfBio)) {
              _tmpBio = null;
            } else {
              _tmpBio = _cursor.getString(_cursorIndexOfBio);
            }
            _item = new CastMember(_tmpId,_tmpName,_tmpRole,_tmpRoleType,_tmpExperience,_tmpPhotoUrl,_tmpActsAppearing,_tmpBio);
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
    final String _sql = "SELECT COUNT(*) FROM cast_members";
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
