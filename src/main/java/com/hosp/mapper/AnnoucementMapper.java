package com.hosp.mapper;

import com.hosp.pojo.Annoucement;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;

import java.sql.SQLException;
import java.util.List;

public interface AnnoucementMapper {


    @Delete("delete from announcement where announcement_id=#{id}")
    void deleteAnnouncementById(int id) throws SQLException;

    @Select("select * from announcement")
    List<Annoucement> getAnnoucementList() throws SQLException;

    @Insert("insert into announcement (announcement_id,title,content,creation_time,creator) values(#{announcementId},#{title},#{content},#{creationTime},#{creator})")
    void addAnnoucement(Annoucement annoucement);
}
