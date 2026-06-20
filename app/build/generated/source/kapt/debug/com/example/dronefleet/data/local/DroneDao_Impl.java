package com.example.dronefleet.data.local;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.example.dronefleet.data.model.Drone;
import java.lang.Class;
import java.lang.Exception;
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
public final class DroneDao_Impl implements DroneDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Drone> __insertionAdapterOfDrone;

  private final SharedSQLiteStatement __preparedStmtOfClearAllDrones;

  public DroneDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfDrone = new EntityInsertionAdapter<Drone>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `drones` (`droneId`,`droneName`,`battery`,`status`,`location`,`altitude`,`speed`,`lastUpdated`) VALUES (?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Drone entity) {
        if (entity.getDroneId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getDroneId());
        }
        if (entity.getDroneName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getDroneName());
        }
        statement.bindLong(3, entity.getBattery());
        if (entity.getStatus() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getStatus());
        }
        if (entity.getLocation() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getLocation());
        }
        statement.bindLong(6, entity.getAltitude());
        statement.bindLong(7, entity.getSpeed());
        statement.bindLong(8, entity.getLastUpdated());
      }
    };
    this.__preparedStmtOfClearAllDrones = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM drones";
        return _query;
      }
    };
  }

  @Override
  public Object insertDrones(final List<Drone> drones,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfDrone.insert(drones);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object clearAllDrones(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfClearAllDrones.acquire();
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
          __preparedStmtOfClearAllDrones.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<Drone>> getAllDronesFlow() {
    final String _sql = "SELECT * FROM drones";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"drones"}, new Callable<List<Drone>>() {
      @Override
      @NonNull
      public List<Drone> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfDroneId = CursorUtil.getColumnIndexOrThrow(_cursor, "droneId");
          final int _cursorIndexOfDroneName = CursorUtil.getColumnIndexOrThrow(_cursor, "droneName");
          final int _cursorIndexOfBattery = CursorUtil.getColumnIndexOrThrow(_cursor, "battery");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "location");
          final int _cursorIndexOfAltitude = CursorUtil.getColumnIndexOrThrow(_cursor, "altitude");
          final int _cursorIndexOfSpeed = CursorUtil.getColumnIndexOrThrow(_cursor, "speed");
          final int _cursorIndexOfLastUpdated = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUpdated");
          final List<Drone> _result = new ArrayList<Drone>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Drone _item;
            final String _tmpDroneId;
            if (_cursor.isNull(_cursorIndexOfDroneId)) {
              _tmpDroneId = null;
            } else {
              _tmpDroneId = _cursor.getString(_cursorIndexOfDroneId);
            }
            final String _tmpDroneName;
            if (_cursor.isNull(_cursorIndexOfDroneName)) {
              _tmpDroneName = null;
            } else {
              _tmpDroneName = _cursor.getString(_cursorIndexOfDroneName);
            }
            final int _tmpBattery;
            _tmpBattery = _cursor.getInt(_cursorIndexOfBattery);
            final String _tmpStatus;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmpStatus = null;
            } else {
              _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            }
            final String _tmpLocation;
            if (_cursor.isNull(_cursorIndexOfLocation)) {
              _tmpLocation = null;
            } else {
              _tmpLocation = _cursor.getString(_cursorIndexOfLocation);
            }
            final int _tmpAltitude;
            _tmpAltitude = _cursor.getInt(_cursorIndexOfAltitude);
            final int _tmpSpeed;
            _tmpSpeed = _cursor.getInt(_cursorIndexOfSpeed);
            final long _tmpLastUpdated;
            _tmpLastUpdated = _cursor.getLong(_cursorIndexOfLastUpdated);
            _item = new Drone(_tmpDroneId,_tmpDroneName,_tmpBattery,_tmpStatus,_tmpLocation,_tmpAltitude,_tmpSpeed,_tmpLastUpdated);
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
  public Object getAllDrones(final Continuation<? super List<Drone>> $completion) {
    final String _sql = "SELECT * FROM drones";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<Drone>>() {
      @Override
      @NonNull
      public List<Drone> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfDroneId = CursorUtil.getColumnIndexOrThrow(_cursor, "droneId");
          final int _cursorIndexOfDroneName = CursorUtil.getColumnIndexOrThrow(_cursor, "droneName");
          final int _cursorIndexOfBattery = CursorUtil.getColumnIndexOrThrow(_cursor, "battery");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "location");
          final int _cursorIndexOfAltitude = CursorUtil.getColumnIndexOrThrow(_cursor, "altitude");
          final int _cursorIndexOfSpeed = CursorUtil.getColumnIndexOrThrow(_cursor, "speed");
          final int _cursorIndexOfLastUpdated = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUpdated");
          final List<Drone> _result = new ArrayList<Drone>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Drone _item;
            final String _tmpDroneId;
            if (_cursor.isNull(_cursorIndexOfDroneId)) {
              _tmpDroneId = null;
            } else {
              _tmpDroneId = _cursor.getString(_cursorIndexOfDroneId);
            }
            final String _tmpDroneName;
            if (_cursor.isNull(_cursorIndexOfDroneName)) {
              _tmpDroneName = null;
            } else {
              _tmpDroneName = _cursor.getString(_cursorIndexOfDroneName);
            }
            final int _tmpBattery;
            _tmpBattery = _cursor.getInt(_cursorIndexOfBattery);
            final String _tmpStatus;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmpStatus = null;
            } else {
              _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            }
            final String _tmpLocation;
            if (_cursor.isNull(_cursorIndexOfLocation)) {
              _tmpLocation = null;
            } else {
              _tmpLocation = _cursor.getString(_cursorIndexOfLocation);
            }
            final int _tmpAltitude;
            _tmpAltitude = _cursor.getInt(_cursorIndexOfAltitude);
            final int _tmpSpeed;
            _tmpSpeed = _cursor.getInt(_cursorIndexOfSpeed);
            final long _tmpLastUpdated;
            _tmpLastUpdated = _cursor.getLong(_cursorIndexOfLastUpdated);
            _item = new Drone(_tmpDroneId,_tmpDroneName,_tmpBattery,_tmpStatus,_tmpLocation,_tmpAltitude,_tmpSpeed,_tmpLastUpdated);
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
  public Flow<Drone> getDroneByIdFlow(final String id) {
    final String _sql = "SELECT * FROM drones WHERE droneId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (id == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, id);
    }
    return CoroutinesRoom.createFlow(__db, false, new String[] {"drones"}, new Callable<Drone>() {
      @Override
      @Nullable
      public Drone call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfDroneId = CursorUtil.getColumnIndexOrThrow(_cursor, "droneId");
          final int _cursorIndexOfDroneName = CursorUtil.getColumnIndexOrThrow(_cursor, "droneName");
          final int _cursorIndexOfBattery = CursorUtil.getColumnIndexOrThrow(_cursor, "battery");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "location");
          final int _cursorIndexOfAltitude = CursorUtil.getColumnIndexOrThrow(_cursor, "altitude");
          final int _cursorIndexOfSpeed = CursorUtil.getColumnIndexOrThrow(_cursor, "speed");
          final int _cursorIndexOfLastUpdated = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUpdated");
          final Drone _result;
          if (_cursor.moveToFirst()) {
            final String _tmpDroneId;
            if (_cursor.isNull(_cursorIndexOfDroneId)) {
              _tmpDroneId = null;
            } else {
              _tmpDroneId = _cursor.getString(_cursorIndexOfDroneId);
            }
            final String _tmpDroneName;
            if (_cursor.isNull(_cursorIndexOfDroneName)) {
              _tmpDroneName = null;
            } else {
              _tmpDroneName = _cursor.getString(_cursorIndexOfDroneName);
            }
            final int _tmpBattery;
            _tmpBattery = _cursor.getInt(_cursorIndexOfBattery);
            final String _tmpStatus;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmpStatus = null;
            } else {
              _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            }
            final String _tmpLocation;
            if (_cursor.isNull(_cursorIndexOfLocation)) {
              _tmpLocation = null;
            } else {
              _tmpLocation = _cursor.getString(_cursorIndexOfLocation);
            }
            final int _tmpAltitude;
            _tmpAltitude = _cursor.getInt(_cursorIndexOfAltitude);
            final int _tmpSpeed;
            _tmpSpeed = _cursor.getInt(_cursorIndexOfSpeed);
            final long _tmpLastUpdated;
            _tmpLastUpdated = _cursor.getLong(_cursorIndexOfLastUpdated);
            _result = new Drone(_tmpDroneId,_tmpDroneName,_tmpBattery,_tmpStatus,_tmpLocation,_tmpAltitude,_tmpSpeed,_tmpLastUpdated);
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
  public Object getDroneById(final String id, final Continuation<? super Drone> $completion) {
    final String _sql = "SELECT * FROM drones WHERE droneId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (id == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, id);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Drone>() {
      @Override
      @Nullable
      public Drone call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfDroneId = CursorUtil.getColumnIndexOrThrow(_cursor, "droneId");
          final int _cursorIndexOfDroneName = CursorUtil.getColumnIndexOrThrow(_cursor, "droneName");
          final int _cursorIndexOfBattery = CursorUtil.getColumnIndexOrThrow(_cursor, "battery");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "location");
          final int _cursorIndexOfAltitude = CursorUtil.getColumnIndexOrThrow(_cursor, "altitude");
          final int _cursorIndexOfSpeed = CursorUtil.getColumnIndexOrThrow(_cursor, "speed");
          final int _cursorIndexOfLastUpdated = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUpdated");
          final Drone _result;
          if (_cursor.moveToFirst()) {
            final String _tmpDroneId;
            if (_cursor.isNull(_cursorIndexOfDroneId)) {
              _tmpDroneId = null;
            } else {
              _tmpDroneId = _cursor.getString(_cursorIndexOfDroneId);
            }
            final String _tmpDroneName;
            if (_cursor.isNull(_cursorIndexOfDroneName)) {
              _tmpDroneName = null;
            } else {
              _tmpDroneName = _cursor.getString(_cursorIndexOfDroneName);
            }
            final int _tmpBattery;
            _tmpBattery = _cursor.getInt(_cursorIndexOfBattery);
            final String _tmpStatus;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmpStatus = null;
            } else {
              _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            }
            final String _tmpLocation;
            if (_cursor.isNull(_cursorIndexOfLocation)) {
              _tmpLocation = null;
            } else {
              _tmpLocation = _cursor.getString(_cursorIndexOfLocation);
            }
            final int _tmpAltitude;
            _tmpAltitude = _cursor.getInt(_cursorIndexOfAltitude);
            final int _tmpSpeed;
            _tmpSpeed = _cursor.getInt(_cursorIndexOfSpeed);
            final long _tmpLastUpdated;
            _tmpLastUpdated = _cursor.getLong(_cursorIndexOfLastUpdated);
            _result = new Drone(_tmpDroneId,_tmpDroneName,_tmpBattery,_tmpStatus,_tmpLocation,_tmpAltitude,_tmpSpeed,_tmpLastUpdated);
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
