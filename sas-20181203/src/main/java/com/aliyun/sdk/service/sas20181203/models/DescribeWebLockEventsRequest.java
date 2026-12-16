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
         * AliUid.
         */
        public Builder aliUid(Long aliUid) {
            this.putQueryParameter("AliUid", aliUid);
            this.aliUid = aliUid;
            return this;
        }

        /**
         * Bid.
         */
        public Builder bid(String bid) {
            this.putQueryParameter("Bid", bid);
            this.bid = bid;
            return this;
        }

        /**
         * CurrentPage.
         */
        public Builder currentPage(Integer currentPage) {
            this.putQueryParameter("CurrentPage", currentPage);
            this.currentPage = currentPage;
            return this;
        }

        /**
         * Dealed.
         */
        public Builder dealed(String dealed) {
            this.putQueryParameter("Dealed", dealed);
            this.dealed = dealed;
            return this;
        }

        /**
         * EventIds.
         */
        public Builder eventIds(String eventIds) {
            this.putQueryParameter("EventIds", eventIds);
            this.eventIds = eventIds;
            return this;
        }

        /**
         * EventName.
         */
        public Builder eventName(String eventName) {
            this.putQueryParameter("EventName", eventName);
            this.eventName = eventName;
            return this;
        }

        /**
         * From.
         */
        public Builder from(String from) {
            this.putQueryParameter("From", from);
            this.from = from;
            return this;
        }

        /**
         * GmtEventEndTs.
         */
        public Builder gmtEventEndTs(Long gmtEventEndTs) {
            this.putQueryParameter("GmtEventEndTs", gmtEventEndTs);
            this.gmtEventEndTs = gmtEventEndTs;
            return this;
        }

        /**
         * GmtEventStartTs.
         */
        public Builder gmtEventStartTs(Long gmtEventStartTs) {
            this.putQueryParameter("GmtEventStartTs", gmtEventStartTs);
            this.gmtEventStartTs = gmtEventStartTs;
            return this;
        }

        /**
         * GroupId.
         */
        public Builder groupId(String groupId) {
            this.putQueryParameter("GroupId", groupId);
            this.groupId = groupId;
            return this;
        }

        /**
         * Lang.
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * Level.
         */
        public Builder level(String level) {
            this.putQueryParameter("Level", level);
            this.level = level;
            return this;
        }

        /**
         * Operation.
         */
        public Builder operation(String operation) {
            this.putQueryParameter("Operation", operation);
            this.operation = operation;
            return this;
        }

        /**
         * PageSize.
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * ProcessName.
         */
        public Builder processName(String processName) {
            this.putQueryParameter("ProcessName", processName);
            this.processName = processName;
            return this;
        }

        /**
         * Remark.
         */
        public Builder remark(String remark) {
            this.putQueryParameter("Remark", remark);
            this.remark = remark;
            return this;
        }

        /**
         * StatusList.
         */
        public Builder statusList(String statusList) {
            this.putQueryParameter("StatusList", statusList);
            this.statusList = statusList;
            return this;
        }

        /**
         * Tag.
         */
        public Builder tag(String tag) {
            this.putQueryParameter("Tag", tag);
            this.tag = tag;
            return this;
        }

        /**
         * TimeBegin.
         */
        public Builder timeBegin(Long timeBegin) {
            this.putQueryParameter("TimeBegin", timeBegin);
            this.timeBegin = timeBegin;
            return this;
        }

        /**
         * TimeEnd.
         */
        public Builder timeEnd(Long timeEnd) {
            this.putQueryParameter("TimeEnd", timeEnd);
            this.timeEnd = timeEnd;
            return this;
        }

        /**
         * Uuid.
         */
        public Builder uuid(String uuid) {
            this.putQueryParameter("Uuid", uuid);
            this.uuid = uuid;
            return this;
        }

        /**
         * Uuids.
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
