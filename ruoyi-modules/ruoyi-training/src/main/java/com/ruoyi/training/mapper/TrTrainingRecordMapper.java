package com.ruoyi.training.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.training.domain.TrTrainingRecord;

/**
 * 训练记录Mapper
 */
public interface TrTrainingRecordMapper
{
    public TrTrainingRecord selectById(Long id);

    public List<TrTrainingRecord> selectList(TrTrainingRecord query);

    public int insert(TrTrainingRecord record);

    public int update(TrTrainingRecord record);

    public int updateStatus(@Param("id") Long id, @Param("status") String status);
}
