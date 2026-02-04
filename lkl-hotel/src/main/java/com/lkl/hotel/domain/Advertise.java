package com.lkl.hotel.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.lkl.common.annotation.Excel;
import com.lkl.common.core.domain.BaseEntity;

/**
 * 广告管理对象 h_advertise
 * 
 * @author ruoyi
 * @date 2026-02-03
 */
public class Advertise extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 序号 */
    private Long id;

    /** 酒店id */
    @Excel(name = "酒店id")
    private Long hotelId;

    /** 标题 */
    @Excel(name = "标题")
    private String title;

    /** 是否跳转（1=是，2=否） */
    @Excel(name = "是否跳转", readConverterExp = "1==是，2=否")
    private Integer type;

    /** 图片地址 */
    @Excel(name = "图片地址")
    private String imageUrl;

    /** 图片跳转地址 */
    @Excel(name = "图片跳转地址")
    private String imagePath;

    /** 开始播放时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "开始播放时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date beginTime;

    /** 接收播放时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "接收播放时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date endTime;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setHotelId(Long hotelId) 
    {
        this.hotelId = hotelId;
    }

    public Long getHotelId() 
    {
        return hotelId;
    }
    public void setTitle(String title) 
    {
        this.title = title;
    }

    public String getTitle() 
    {
        return title;
    }
    public void setType(Integer type) 
    {
        this.type = type;
    }

    public Integer getType() 
    {
        return type;
    }
    public void setImageUrl(String imageUrl) 
    {
        this.imageUrl = imageUrl;
    }

    public String getImageUrl() 
    {
        return imageUrl;
    }
    public void setImagePath(String imagePath) 
    {
        this.imagePath = imagePath;
    }

    public String getImagePath() 
    {
        return imagePath;
    }
    public void setBeginTime(Date beginTime) 
    {
        this.beginTime = beginTime;
    }

    public Date getBeginTime() 
    {
        return beginTime;
    }
    public void setEndTime(Date endTime) 
    {
        this.endTime = endTime;
    }

    public Date getEndTime() 
    {
        return endTime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("hotelId", getHotelId())
            .append("title", getTitle())
            .append("type", getType())
            .append("imageUrl", getImageUrl())
            .append("imagePath", getImagePath())
            .append("beginTime", getBeginTime())
            .append("endTime", getEndTime())
            .append("createTime", getCreateTime())
            .toString();
    }
}
