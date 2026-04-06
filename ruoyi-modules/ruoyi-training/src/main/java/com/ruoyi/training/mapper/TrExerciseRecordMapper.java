package com.ruoyi.training.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.training.domain.TrExerciseRecord;

/**
 * 训练项目执行记录Mapper
 */
public interface TrExerciseRecordMapper
{
    public TrExerciseRecord selectById(Long id);

    public List<TrExerciseRecord> selectByRecordId(Long recordId);

    public int insert(TrExerciseRecord record);

    public int batchInsert(List<TrExerciseRecord> records);

    /**
     * 乐观锁更新：WHERE id = #{id} AND version = #{oldVersion}
     */
    public int updateWithVersion(TrExerciseRecord record);
}
