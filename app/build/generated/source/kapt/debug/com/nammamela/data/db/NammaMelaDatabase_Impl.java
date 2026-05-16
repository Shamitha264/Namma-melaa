package com.nammamela.data.db;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class NammaMelaDatabase_Impl extends NammaMelaDatabase {
  private volatile PlayDao _playDao;

  private volatile SeatDao _seatDao;

  private volatile CastDao _castDao;

  private volatile FanCommentDao _fanCommentDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `plays` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `title` TEXT NOT NULL, `language` TEXT NOT NULL, `genre` TEXT NOT NULL, `showTime` TEXT NOT NULL, `duration` TEXT NOT NULL, `numberOfActs` INTEGER NOT NULL, `venue` TEXT NOT NULL, `posterUrl` TEXT NOT NULL, `isTonight` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `seats` (`seatId` TEXT NOT NULL, `rowLabel` TEXT NOT NULL, `seatNumber` INTEGER NOT NULL, `sectionType` TEXT NOT NULL, `status` TEXT NOT NULL, `bookedByName` TEXT NOT NULL, `bookedAt` INTEGER NOT NULL, PRIMARY KEY(`seatId`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `cast_members` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `role` TEXT NOT NULL, `roleType` TEXT NOT NULL, `experience` TEXT NOT NULL, `photoUrl` TEXT NOT NULL, `actsAppearing` TEXT NOT NULL, `bio` TEXT NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `fan_comments` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `fanName` TEXT NOT NULL, `comment` TEXT NOT NULL, `claps` INTEGER NOT NULL, `postedAt` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '29417b4f0c1b8ebf1d686c740269d09f')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `plays`");
        db.execSQL("DROP TABLE IF EXISTS `seats`");
        db.execSQL("DROP TABLE IF EXISTS `cast_members`");
        db.execSQL("DROP TABLE IF EXISTS `fan_comments`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsPlays = new HashMap<String, TableInfo.Column>(11);
        _columnsPlays.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPlays.put("title", new TableInfo.Column("title", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPlays.put("language", new TableInfo.Column("language", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPlays.put("genre", new TableInfo.Column("genre", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPlays.put("showTime", new TableInfo.Column("showTime", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPlays.put("duration", new TableInfo.Column("duration", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPlays.put("numberOfActs", new TableInfo.Column("numberOfActs", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPlays.put("venue", new TableInfo.Column("venue", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPlays.put("posterUrl", new TableInfo.Column("posterUrl", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPlays.put("isTonight", new TableInfo.Column("isTonight", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPlays.put("updatedAt", new TableInfo.Column("updatedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPlays = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesPlays = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoPlays = new TableInfo("plays", _columnsPlays, _foreignKeysPlays, _indicesPlays);
        final TableInfo _existingPlays = TableInfo.read(db, "plays");
        if (!_infoPlays.equals(_existingPlays)) {
          return new RoomOpenHelper.ValidationResult(false, "plays(com.nammamela.model.Play).\n"
                  + " Expected:\n" + _infoPlays + "\n"
                  + " Found:\n" + _existingPlays);
        }
        final HashMap<String, TableInfo.Column> _columnsSeats = new HashMap<String, TableInfo.Column>(7);
        _columnsSeats.put("seatId", new TableInfo.Column("seatId", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSeats.put("rowLabel", new TableInfo.Column("rowLabel", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSeats.put("seatNumber", new TableInfo.Column("seatNumber", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSeats.put("sectionType", new TableInfo.Column("sectionType", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSeats.put("status", new TableInfo.Column("status", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSeats.put("bookedByName", new TableInfo.Column("bookedByName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSeats.put("bookedAt", new TableInfo.Column("bookedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysSeats = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesSeats = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoSeats = new TableInfo("seats", _columnsSeats, _foreignKeysSeats, _indicesSeats);
        final TableInfo _existingSeats = TableInfo.read(db, "seats");
        if (!_infoSeats.equals(_existingSeats)) {
          return new RoomOpenHelper.ValidationResult(false, "seats(com.nammamela.model.Seat).\n"
                  + " Expected:\n" + _infoSeats + "\n"
                  + " Found:\n" + _existingSeats);
        }
        final HashMap<String, TableInfo.Column> _columnsCastMembers = new HashMap<String, TableInfo.Column>(8);
        _columnsCastMembers.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCastMembers.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCastMembers.put("role", new TableInfo.Column("role", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCastMembers.put("roleType", new TableInfo.Column("roleType", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCastMembers.put("experience", new TableInfo.Column("experience", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCastMembers.put("photoUrl", new TableInfo.Column("photoUrl", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCastMembers.put("actsAppearing", new TableInfo.Column("actsAppearing", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCastMembers.put("bio", new TableInfo.Column("bio", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysCastMembers = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesCastMembers = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoCastMembers = new TableInfo("cast_members", _columnsCastMembers, _foreignKeysCastMembers, _indicesCastMembers);
        final TableInfo _existingCastMembers = TableInfo.read(db, "cast_members");
        if (!_infoCastMembers.equals(_existingCastMembers)) {
          return new RoomOpenHelper.ValidationResult(false, "cast_members(com.nammamela.model.CastMember).\n"
                  + " Expected:\n" + _infoCastMembers + "\n"
                  + " Found:\n" + _existingCastMembers);
        }
        final HashMap<String, TableInfo.Column> _columnsFanComments = new HashMap<String, TableInfo.Column>(5);
        _columnsFanComments.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFanComments.put("fanName", new TableInfo.Column("fanName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFanComments.put("comment", new TableInfo.Column("comment", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFanComments.put("claps", new TableInfo.Column("claps", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFanComments.put("postedAt", new TableInfo.Column("postedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysFanComments = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesFanComments = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoFanComments = new TableInfo("fan_comments", _columnsFanComments, _foreignKeysFanComments, _indicesFanComments);
        final TableInfo _existingFanComments = TableInfo.read(db, "fan_comments");
        if (!_infoFanComments.equals(_existingFanComments)) {
          return new RoomOpenHelper.ValidationResult(false, "fan_comments(com.nammamela.model.FanComment).\n"
                  + " Expected:\n" + _infoFanComments + "\n"
                  + " Found:\n" + _existingFanComments);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "29417b4f0c1b8ebf1d686c740269d09f", "f7c151085dd7407a1cc1203e3d242ca7");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "plays","seats","cast_members","fan_comments");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `plays`");
      _db.execSQL("DELETE FROM `seats`");
      _db.execSQL("DELETE FROM `cast_members`");
      _db.execSQL("DELETE FROM `fan_comments`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(PlayDao.class, PlayDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(SeatDao.class, SeatDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(CastDao.class, CastDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(FanCommentDao.class, FanCommentDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public PlayDao playDao() {
    if (_playDao != null) {
      return _playDao;
    } else {
      synchronized(this) {
        if(_playDao == null) {
          _playDao = new PlayDao_Impl(this);
        }
        return _playDao;
      }
    }
  }

  @Override
  public SeatDao seatDao() {
    if (_seatDao != null) {
      return _seatDao;
    } else {
      synchronized(this) {
        if(_seatDao == null) {
          _seatDao = new SeatDao_Impl(this);
        }
        return _seatDao;
      }
    }
  }

  @Override
  public CastDao castDao() {
    if (_castDao != null) {
      return _castDao;
    } else {
      synchronized(this) {
        if(_castDao == null) {
          _castDao = new CastDao_Impl(this);
        }
        return _castDao;
      }
    }
  }

  @Override
  public FanCommentDao fanCommentDao() {
    if (_fanCommentDao != null) {
      return _fanCommentDao;
    } else {
      synchronized(this) {
        if(_fanCommentDao == null) {
          _fanCommentDao = new FanCommentDao_Impl(this);
        }
        return _fanCommentDao;
      }
    }
  }
}
