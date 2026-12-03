package com.workout.app.data.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.workout.app.data.model.Exercise;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.StringBuilder;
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
public final class ExerciseDao_Impl implements ExerciseDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Exercise> __insertionAdapterOfExercise;

  public ExerciseDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfExercise = new EntityInsertionAdapter<Exercise>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR IGNORE INTO `exercises` (`id`,`name`,`category`,`description`,`targetMuscles`,`exerciseType`,`defaultSets`,`defaultReps`,`defaultDurationSeconds`,`contractSeconds`,`releaseSeconds`,`restBetweenSetsSeconds`,`tips`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Exercise entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getName());
        statement.bindString(3, entity.getCategory());
        statement.bindString(4, entity.getDescription());
        statement.bindString(5, entity.getTargetMuscles());
        statement.bindString(6, entity.getExerciseType());
        statement.bindLong(7, entity.getDefaultSets());
        statement.bindLong(8, entity.getDefaultReps());
        statement.bindLong(9, entity.getDefaultDurationSeconds());
        statement.bindLong(10, entity.getContractSeconds());
        statement.bindLong(11, entity.getReleaseSeconds());
        statement.bindLong(12, entity.getRestBetweenSetsSeconds());
        statement.bindString(13, entity.getTips());
      }
    };
  }

  @Override
  public Object insertAll(final List<Exercise> exercises,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfExercise.insert(exercises);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object getById(final int id, final Continuation<? super Exercise> $completion) {
    final String _sql = "SELECT * FROM exercises WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Exercise>() {
      @Override
      @Nullable
      public Exercise call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfTargetMuscles = CursorUtil.getColumnIndexOrThrow(_cursor, "targetMuscles");
          final int _cursorIndexOfExerciseType = CursorUtil.getColumnIndexOrThrow(_cursor, "exerciseType");
          final int _cursorIndexOfDefaultSets = CursorUtil.getColumnIndexOrThrow(_cursor, "defaultSets");
          final int _cursorIndexOfDefaultReps = CursorUtil.getColumnIndexOrThrow(_cursor, "defaultReps");
          final int _cursorIndexOfDefaultDurationSeconds = CursorUtil.getColumnIndexOrThrow(_cursor, "defaultDurationSeconds");
          final int _cursorIndexOfContractSeconds = CursorUtil.getColumnIndexOrThrow(_cursor, "contractSeconds");
          final int _cursorIndexOfReleaseSeconds = CursorUtil.getColumnIndexOrThrow(_cursor, "releaseSeconds");
          final int _cursorIndexOfRestBetweenSetsSeconds = CursorUtil.getColumnIndexOrThrow(_cursor, "restBetweenSetsSeconds");
          final int _cursorIndexOfTips = CursorUtil.getColumnIndexOrThrow(_cursor, "tips");
          final Exercise _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpCategory;
            _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final String _tmpTargetMuscles;
            _tmpTargetMuscles = _cursor.getString(_cursorIndexOfTargetMuscles);
            final String _tmpExerciseType;
            _tmpExerciseType = _cursor.getString(_cursorIndexOfExerciseType);
            final int _tmpDefaultSets;
            _tmpDefaultSets = _cursor.getInt(_cursorIndexOfDefaultSets);
            final int _tmpDefaultReps;
            _tmpDefaultReps = _cursor.getInt(_cursorIndexOfDefaultReps);
            final int _tmpDefaultDurationSeconds;
            _tmpDefaultDurationSeconds = _cursor.getInt(_cursorIndexOfDefaultDurationSeconds);
            final int _tmpContractSeconds;
            _tmpContractSeconds = _cursor.getInt(_cursorIndexOfContractSeconds);
            final int _tmpReleaseSeconds;
            _tmpReleaseSeconds = _cursor.getInt(_cursorIndexOfReleaseSeconds);
            final int _tmpRestBetweenSetsSeconds;
            _tmpRestBetweenSetsSeconds = _cursor.getInt(_cursorIndexOfRestBetweenSetsSeconds);
            final String _tmpTips;
            _tmpTips = _cursor.getString(_cursorIndexOfTips);
            _result = new Exercise(_tmpId,_tmpName,_tmpCategory,_tmpDescription,_tmpTargetMuscles,_tmpExerciseType,_tmpDefaultSets,_tmpDefaultReps,_tmpDefaultDurationSeconds,_tmpContractSeconds,_tmpReleaseSeconds,_tmpRestBetweenSetsSeconds,_tmpTips);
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
  public Object getByIds(final List<Integer> ids,
      final Continuation<? super List<Exercise>> $completion) {
    final StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("SELECT * FROM exercises WHERE id IN (");
    final int _inputSize = ids.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(")");
    final String _sql = _stringBuilder.toString();
    final int _argCount = 0 + _inputSize;
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, _argCount);
    int _argIndex = 1;
    for (int _item : ids) {
      _statement.bindLong(_argIndex, _item);
      _argIndex++;
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<Exercise>>() {
      @Override
      @NonNull
      public List<Exercise> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfTargetMuscles = CursorUtil.getColumnIndexOrThrow(_cursor, "targetMuscles");
          final int _cursorIndexOfExerciseType = CursorUtil.getColumnIndexOrThrow(_cursor, "exerciseType");
          final int _cursorIndexOfDefaultSets = CursorUtil.getColumnIndexOrThrow(_cursor, "defaultSets");
          final int _cursorIndexOfDefaultReps = CursorUtil.getColumnIndexOrThrow(_cursor, "defaultReps");
          final int _cursorIndexOfDefaultDurationSeconds = CursorUtil.getColumnIndexOrThrow(_cursor, "defaultDurationSeconds");
          final int _cursorIndexOfContractSeconds = CursorUtil.getColumnIndexOrThrow(_cursor, "contractSeconds");
          final int _cursorIndexOfReleaseSeconds = CursorUtil.getColumnIndexOrThrow(_cursor, "releaseSeconds");
          final int _cursorIndexOfRestBetweenSetsSeconds = CursorUtil.getColumnIndexOrThrow(_cursor, "restBetweenSetsSeconds");
          final int _cursorIndexOfTips = CursorUtil.getColumnIndexOrThrow(_cursor, "tips");
          final List<Exercise> _result = new ArrayList<Exercise>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Exercise _item_1;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpCategory;
            _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final String _tmpTargetMuscles;
            _tmpTargetMuscles = _cursor.getString(_cursorIndexOfTargetMuscles);
            final String _tmpExerciseType;
            _tmpExerciseType = _cursor.getString(_cursorIndexOfExerciseType);
            final int _tmpDefaultSets;
            _tmpDefaultSets = _cursor.getInt(_cursorIndexOfDefaultSets);
            final int _tmpDefaultReps;
            _tmpDefaultReps = _cursor.getInt(_cursorIndexOfDefaultReps);
            final int _tmpDefaultDurationSeconds;
            _tmpDefaultDurationSeconds = _cursor.getInt(_cursorIndexOfDefaultDurationSeconds);
            final int _tmpContractSeconds;
            _tmpContractSeconds = _cursor.getInt(_cursorIndexOfContractSeconds);
            final int _tmpReleaseSeconds;
            _tmpReleaseSeconds = _cursor.getInt(_cursorIndexOfReleaseSeconds);
            final int _tmpRestBetweenSetsSeconds;
            _tmpRestBetweenSetsSeconds = _cursor.getInt(_cursorIndexOfRestBetweenSetsSeconds);
            final String _tmpTips;
            _tmpTips = _cursor.getString(_cursorIndexOfTips);
            _item_1 = new Exercise(_tmpId,_tmpName,_tmpCategory,_tmpDescription,_tmpTargetMuscles,_tmpExerciseType,_tmpDefaultSets,_tmpDefaultReps,_tmpDefaultDurationSeconds,_tmpContractSeconds,_tmpReleaseSeconds,_tmpRestBetweenSetsSeconds,_tmpTips);
            _result.add(_item_1);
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
