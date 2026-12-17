// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link DescribeWebLockEventsRequest} extends {@link RequestModel}
 *
 * <p>DescribeWebLockEventsRequest</p>
 */
public class DescribeWebLockEventsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AliUid")
    private Long aliUid;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Bid")
    private String bid;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CurrentPage")
    private Integer currentPage;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Dealed")
    private String dealed;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EventIds")
    private String eventIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EventName")
    private String eventName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("From")
    private String from;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GmtEventEndTs")
    private Long gmtEventEndTs;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GmtEventStartTs")
    private Long gmtEventStartTs;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GroupId")
    private String groupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Level")
    private String level;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Operation")
    private String operation;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProcessName")
    private String processName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Remark")
    private String remark;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StatusList")
    private String statusList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Tag")
    private String tag;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TimeBegin")
    private Long timeBegin;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TimeEnd")
    private Long timeEnd;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Uuid")
    private String uuid;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Uuids")
    private String uuids;

    private DescribeWebLockEventsRequest(Builder builder) {
        super(builder);
        this.aliUid = builder.aliUid;
        this.bid = builder.bid;
        this.currentPage = builder.currentPage;
        this.dealed = builder.dealed;
        this.eventIds = builder.eventIds;
        this.eventName = builder.eventName;
        this.from = builder.from;
        this.gmtEventEndTs = builder.gmtEventEndTs;
        this.gmtEventStartTs = builder.gmtEventStartTs;
        this.groupId = builder.groupId;
        this.lang = builder.lang;
        this.level = builder.level;
        this.operation = builder.operation;
        this.pageSize = builder.pageSize;
        this.processName = builder.processName;
        this.remark = builder.remark;
        this.statusList = builder.statusList;
        this.tag = builder.tag;
        this.timeBegin = builder.timeBegin;
        this.timeEnd = builder.timeEnd;
        this.uuid = builder.uuid;
        this.uuids = builder.uuids;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeWebLockEventsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return aliUid
     */
    public Long getAliUid() {
        return this.aliUid;
    }

    /**
     * @return bid
     */
    public String getBid() {
        return this.bid;
    }

    /**
     * @return currentPage
     */
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    /**
     * @return dealed
     */
    public String getDealed() {
        return this.dealed;
    }

    /**
     * @return eventIds
     */
    public String getEventIds() {
        return this.eventIds;
    }

    /**
     * @return eventName
     */
    public String getEventName() {
        return this.eventName;
    }

    /**
     * @return from
     */
    public String getFrom() {
        return this.from;
    }

    /**
     * @return gmtEventEndTs
     */
    public Long getGmtEventEndTs() {
        return this.gmtEventEndTs;
    }

    /**
     * @return gmtEventStartTs
     */
    public Long getGmtEventStartTs() {
        return this.gmtEventStartTs;
    }

    /**
     * @return groupId
     */
    public String getGroupId() {
        return this.groupId;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return level
     */
    public String getLevel() {
        return this.level;
    }

    /**
     * @return operation
     */
    public String getOperation() {
        return this.operation;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return processName
     */
    public String getProcessName() {
        return this.processName;
    }

    /**
     * @return remark
     */
    public String getRemark() {
        return this.remark;
    }

    /**
     * @return statusList
     */
    public String getStatusList() {
        return this.statusList;
    }

    /**
     * @return tag
     */
    public String getTag() {
        return this.tag;
    }

    /**
     * @return timeBegin
     */
    public Long getTimeBegin() {
        return this.timeBegin;
    }

    /**
     * @return timeEnd
     */
    public Long getTimeEnd() {
        return this.timeEnd;
    }

    /**
     * @return uuid
     */
    public String getUuid() {
        return this.uuid;
    }

    /**
     * @return uuids
     */
    public String getUuids() {
        return this.uuids;
    }

    public static final class Builder extends Request.Builder<DescribeWebLockEventsRequest, Builder> {
        private Long aliUid; 
        private String bid; 
        private Integer currentPage; 
        private String dealed; 
        private String eventIds; 
        private String eventName; 
        private String from; 
        private Long gmtEventEndTs; 
        private Long gmtEventStartTs; 
        private String groupId; 
        private String lang; 
        private String level; 
        private String operation; 
        private Integer pageSize; 
        private String processName; 
        private String remark; 
        private String statusList; 
        private String tag; 
        private Long timeBegin; 
        private Long timeEnd; 
        private String uuid; 
        private String uuids; 

        private Builder() {
            super();
        } 

        private Builder(DescribeWebLockEventsRequest request) {
            super(request);
            this.aliUid = request.aliUid;
            this.bid = request.bid;
            this.currentPage = request.currentPage;
            this.dealed = request.dealed;
            this.eventIds = request.eventIds;
            this.eventName = request.eventName;
            this.from = request.from;
            this.gmtEventEndTs = request.gmtEventEndTs;
            this.gmtEventStartTs = request.gmtEventStartTs;
            this.groupId = request.groupId;
            this.lang = request.lang;
            this.level = request.level;
            this.operation = request.operation;
            this.pageSize = request.pageSize;
            this.processName = request.processName;
            this.remark = request.remark;
            this.statusList = request.statusList;
            this.tag = request.tag;
            this.timeBegin = request.timeBegin;
            this.timeEnd = request.timeEnd;
            this.uuid = request.uuid;
            this.uuids = request.uuids;
        } 

        /**
         * <p>The UID of the Alibaba Cloud account. This parameter is automatically populated by the POP gateway based on the caller identity. If you explicitly specify a value, the specified value is used. If this parameter is empty, an invalid parameter error is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>127608589417****</p>
         */
        public Builder aliUid(Long aliUid) {
            this.putQueryParameter("AliUid", aliUid);
            this.aliUid = aliUid;
            return this;
        }

        /**
         * <p>The channel BID. This parameter is automatically populated by the POP gateway based on the caller identity and is not consumed by this operation. Valid values:</p>
         * <ul>
         * <li><strong>26842</strong>: China site.</li>
         * <li><strong>26888</strong>: International site.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>26842</p>
         */
        public Builder bid(String bid) {
            this.putQueryParameter("Bid", bid);
            this.bid = bid;
            return this;
        }

        /**
         * <p>The page number of the returned page. Default value: <strong>1</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder currentPage(Integer currentPage) {
            this.putQueryParameter("CurrentPage", currentPage);
            this.currentPage = currentPage;
            return this;
        }

        /**
         * <p>Specifies whether the queried web tamper-proofing events are handled. Valid values:</p>
         * <ul>
         * <li><strong>n</strong>: Not handled.</li>
         * <li><strong>y</strong>: Handled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>n</p>
         */
        public Builder dealed(String dealed) {
            this.putQueryParameter("Dealed", dealed);
            this.dealed = dealed;
            return this;
        }

        /**
         * <p>Reserved parameter. This operation does not consume this parameter, and any value does not affect the query result. The event IDs are consumed by the ModifyWebLockOperateEvents operation. Separate multiple event IDs with commas (,).</p>
         * 
         * <strong>example:</strong>
         * <p>3555953980</p>
         */
        public Builder eventIds(String eventIds) {
            this.putQueryParameter("EventIds", eventIds);
            this.eventIds = eventIds;
            return this;
        }

        /**
         * <p>The name of the web tamper-proofing event. Fuzzy match is supported. You can specify a partial string of the full event name. Valid values:</p>
         * <ul>
         * <li><strong>异常添加文件</strong>: Abnormal file addition event.</li>
         * <li><strong>异常修改文件</strong>: Abnormal file modification event.</li>
         * <li><strong>异常删除文件</strong>: Abnormal file deletion event.<blockquote>
         * <p>If the language is set to English (Lang=en), the valid values are <strong>File Added</strong>, <strong>File Modified</strong>, and <strong>File Deleted</strong>. If you specify a value that does not match any event, an empty list is returned.</p>
         * </blockquote>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>异常修改文件</p>
         */
        public Builder eventName(String eventName) {
            this.putQueryParameter("EventName", eventName);
            this.eventName = eventName;
            return this;
        }

        /**
         * <p>Reserved parameter. This operation does not consume this parameter, and any value does not affect the query result. The data source identifier. Set the value to <strong>sas</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>sas</p>
         */
        public Builder from(String from) {
            this.putQueryParameter("From", from);
            this.from = from;
            return this;
        }

        /**
         * <p>Reserved parameter. This operation does not consume this parameter, and any value does not affect the query result. The end time of the event occurrence range used by the web tamper-proofing event statistics operation. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1657244824669</p>
         */
        public Builder gmtEventEndTs(Long gmtEventEndTs) {
            this.putQueryParameter("GmtEventEndTs", gmtEventEndTs);
            this.gmtEventEndTs = gmtEventEndTs;
            return this;
        }

        /**
         * <p>Reserved parameter. This operation does not consume this parameter, and any value does not affect the query result. The start time of the event occurrence range used by the web tamper-proofing event statistics operation. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1657244824669</p>
         */
        public Builder gmtEventStartTs(Long gmtEventStartTs) {
            this.putQueryParameter("GmtEventStartTs", gmtEventStartTs);
            this.gmtEventStartTs = gmtEventStartTs;
            return this;
        }

        /**
         * <p>The IDs of the asset groups. Separate multiple IDs with commas (,).</p>
         * <blockquote>
         * <p>You can call the <a href="~~DescribeAllGroups~~">DescribeAllGroups</a> operation to query the asset group IDs.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>18768</p>
         */
        public Builder groupId(String groupId) {
            this.putQueryParameter("GroupId", groupId);
            this.groupId = groupId;
            return this;
        }

        /**
         * <p>The language of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
         * <ul>
         * <li><strong>zh</strong>: Chinese.</li>
         * <li><strong>en</strong>: English.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The vulnerability priority of the event. Separate multiple priorities with commas (,). Only <strong>medium</strong> (medium-risk) is supported. The specified value must include medium. Otherwise, an empty list is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>medium</p>
         */
        public Builder level(String level) {
            this.putQueryParameter("Level", level);
            this.level = level;
            return this;
        }

        /**
         * <p>Reserved parameter. This operation does not consume this parameter, and any value does not affect the query result. The event handling operation type is consumed by the ModifyWebLockOperateEvents operation. Valid values:</p>
         * <ul>
         * <li><strong>mark_mis_info</strong>: Mark as false positive.</li>
         * <li><strong>rm_mark_mis_info</strong>: Unmark as false positive.</li>
         * <li><strong>offline_handled</strong>: Handled offline.</li>
         * <li><strong>whitelist</strong>: Add to whitelist.</li>
         * <li><strong>rm_whitelist</strong>: Remove from whitelist.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>whitelist</p>
         */
        public Builder operation(String operation) {
            this.putQueryParameter("Operation", operation);
            this.operation = operation;
            return this;
        }

        /**
         * <p>The number of tamper-proofing events to return on each page during a paged query. Default value: <strong>10</strong>. If you specify a value less than or equal to 0 or greater than 1,000,000, the default value 10 is used.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>Reserved parameter. This operation does not consume this parameter, and any value does not affect the query result. The name of the process.</p>
         * 
         * <strong>example:</strong>
         * <p>cron</p>
         */
        public Builder processName(String processName) {
            this.putQueryParameter("ProcessName", processName);
            this.processName = processName;
            return this;
        }

        /**
         * <p>The name of the asset.</p>
         * <blockquote>
         * <p>Call the <a href="~~DescribeCloudCenterInstances~~">DescribeCloudCenterInstances</a> operation to query the asset name.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>test-ecs</p>
         */
        public Builder remark(String remark) {
            this.putQueryParameter("Remark", remark);
            this.remark = remark;
            return this;
        }

        /**
         * <p>The statuses of the events. Separate multiple statuses with commas (,). Valid values:</p>
         * <ul>
         * <li><strong>1</strong>: Not handled.</li>
         * <li><strong>2</strong>: Ignored.</li>
         * <li><strong>4</strong>: Handled offline.</li>
         * <li><strong>8</strong>: False positive.</li>
         * <li><strong>10</strong>: Added to whitelist.</li>
         * <li><strong>16</strong>: Handling.</li>
         * <li><strong>32</strong>: Defended.</li>
         * <li><strong>64</strong>: Invalidated.</li>
         * <li><strong>128</strong>: Deleted.</li>
         * <li><strong>512</strong>: Automatically handled.<blockquote>
         * <p>If both Dealed and StatusList are specified, the intersection of the corresponding status sets is used.</p>
         * </blockquote>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1,2</p>
         */
        public Builder statusList(String statusList) {
            this.putQueryParameter("StatusList", statusList);
            this.statusList = statusList;
            return this;
        }

        /**
         * <p>The IDs of the asset tags. Separate multiple IDs with commas (,).</p>
         * <blockquote>
         * <p>You can call the <a href="~~DescribeGroupedTags~~">DescribeGroupedTags</a> operation to query the asset tag IDs.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>3897941</p>
         */
        public Builder tag(String tag) {
            this.putQueryParameter("Tag", tag);
            this.tag = tag;
            return this;
        }

        /**
         * <p>Reserved parameter. This operation does not consume this parameter, and any value does not affect the query result.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder timeBegin(Long timeBegin) {
            this.putQueryParameter("TimeBegin", timeBegin);
            this.timeBegin = timeBegin;
            return this;
        }

        /**
         * <p>Reserved parameter. This operation does not consume this parameter, and any value does not affect the query result.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder timeEnd(Long timeEnd) {
            this.putQueryParameter("TimeEnd", timeEnd);
            this.timeEnd = timeEnd;
            return this;
        }

        /**
         * <p>Reserved parameter. This operation does not consume this parameter, and any value does not affect the query result. The UUID of the asset instance.</p>
         * 
         * <strong>example:</strong>
         * <p>49e25e0f-bb51-4a5a-a1b3-13a4ddaa****</p>
         */
        public Builder uuid(String uuid) {
            this.putQueryParameter("Uuid", uuid);
            this.uuid = uuid;
            return this;
        }

        /**
         * <p>Reserved parameter. This operation does not consume this parameter, and any value does not affect the query result. The UUIDs of the asset instances. Separate multiple UUIDs with commas (,).</p>
         * 
         * <strong>example:</strong>
         * <p>bb5d2484-f10e-450d-8917-3e79667e****,0e7c2fcd-7100-42c7-a21a-db6e4f32****</p>
         */
        public Builder uuids(String uuids) {
            this.putQueryParameter("Uuids", uuids);
            this.uuids = uuids;
            return this;
        }

        @Override
        public DescribeWebLockEventsRequest build() {
            return new DescribeWebLockEventsRequest(this);
        } 

    } 

}
