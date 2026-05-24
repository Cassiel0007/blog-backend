package com.pumpstation.mapper;

import com.pumpstation.entity.Article;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ArticleMapper {

    //查询所以文章
    @Select("SELECT * FROM article")
    List<Article> findAll();

    //根据id查询文章
    @Select("SELECT * FROM article WHERE id = #{id}")
    Article findById(Long id);

    //插入文章
    @Insert("INSERT INTO article(title,content,create_time) VALUES(#{title}),#{content},#{createTime}")
    @Options(useGeneratedKeys = true,keyProperty = "id")
    int insert(Article article);

    //更新文章
    @Update("UPDATE article SET title=#{title},content=#{content},create_time=#{createTime} WHERE id=#{id}")
    int update(Article article);

    //删除文章
    @Delete("DELETE FROM article WHERE id=#{id}")
    int deleteById(Long id);
}
