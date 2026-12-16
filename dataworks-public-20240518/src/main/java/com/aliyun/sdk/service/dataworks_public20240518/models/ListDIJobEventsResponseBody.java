// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataworks_public20240518.models;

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
 * {@link ListDIJobEventsResponseBody} extends {@link TeaModel}
 *
 * <p>ListDIJobEventsResponseBody</p>
 */
public class ListDIJobEventsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("PagingInfo")
    private PagingInfo pagingInfo;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ListDIJobEventsResponseBody(Builder builder) {
        this.pagingInfo = builder.pagingInfo;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListDIJobEventsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return pagingInfo
     */
    public PagingInfo getPagingInfo() {
        return this.pagingInfo;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private PagingInfo pagingInfo; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListDIJobEventsResponseBody model) {
            this.pagingInfo = model.pagingInfo;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The pagination information.</p>
         */
        public Builder pagingInfo(PagingInfo pagingInfo) {
            this.pagingInfo = pagingInfo;
            return this;
        }

        /**
         * <p>The ID of the request. You can use the ID to locate logs and troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>645F6D68-9C29-5961-80B1-BDD4****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListDIJobEventsResponseBody build() {
            return new ListDIJobEventsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListDIJobEventsResponseBody} extends {@link TeaModel}
     *
     * <p>ListDIJobEventsResponseBody</p>
     */
    public static class DIJobEvent extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Action")
        private String action;

        @com.aliyun.core.annotation.NameInMap("Channels")
        private String channels;

        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("Detail")
        private String detail;

        @com.aliyun.core.annotation.NameInMap("DstSql")
        private String dstSql;

        @com.aliyun.core.annotation.NameInMap("DstTable")
        private String dstTable;

        @com.aliyun.core.annotation.NameInMap("FailoverMessage")
        private String failoverMessage;

        @com.aliyun.core.annotation.NameInMap("Id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("Severity")
        private String severity;

        @com.aliyun.core.annotation.NameInMap("SrcSql")
        private String srcSql;

        @com.aliyun.core.annotation.NameInMap("SrcTable")
        private String srcTable;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private DIJobEvent(Builder builder) {
            this.action = builder.action;
            this.channels = builder.channels;
            this.createTime = builder.createTime;
            this.detail = builder.detail;
            this.dstSql = builder.dstSql;
            this.dstTable = builder.dstTable;
            this.failoverMessage = builder.failoverMessage;
            this.id = builder.id;
            this.severity = builder.severity;
            this.srcSql = builder.srcSql;
            this.srcTable = builder.srcTable;
            this.status = builder.status;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DIJobEvent create() {
            return builder().build();
        }

        /**
         * @return action
         */
        public String getAction() {
            return this.action;
        }

        /**
         * @return channels
         */
        public String getChannels() {
            return this.channels;
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return detail
         */
        public String getDetail() {
            return this.detail;
        }

        /**
         * @return dstSql
         */
        public String getDstSql() {
            return this.dstSql;
        }

        /**
         * @return dstTable
         */
        public String getDstTable() {
            return this.dstTable;
        }

        /**
         * @return failoverMessage
         */
        public String getFailoverMessage() {
            return this.failoverMessage;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return severity
         */
        public String getSeverity() {
            return this.severity;
        }

        /**
         * @return srcSql
         */
        public String getSrcSql() {
            return this.srcSql;
        }

        /**
         * @return srcTable
         */
        public String getSrcTable() {
            return this.srcTable;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String action; 
            private String channels; 
            private String createTime; 
            private String detail; 
            private String dstSql; 
            private String dstTable; 
            private String failoverMessage; 
            private String id; 
            private String severity; 
            private String srcSql; 
            private String srcTable; 
            private String status; 
            private String type; 

            private Builder() {
            } 

            private Builder(DIJobEvent model) {
                this.action = model.action;
                this.channels = model.channels;
                this.createTime = model.createTime;
                this.detail = model.detail;
                this.dstSql = model.dstSql;
                this.dstTable = model.dstTable;
                this.failoverMessage = model.failoverMessage;
                this.id = model.id;
                this.severity = model.severity;
                this.srcSql = model.srcSql;
                this.srcTable = model.srcTable;
                this.status = model.status;
                this.type = model.type;
            } 

            /**
             * <p>The processing result of the DDL event. Valid values: Critical, Ignore, Normal, and Warning.</p>
             * 
             * <strong>example:</strong>
             * <p>Ignore</p>
             */
            public Builder action(String action) {
                this.action = action;
                return this;
            }

            /**
             * <p>The notification method of the alert. Valid values: Phone, Mail, Sms, Ding, and Webhook.</p>
             * 
             * <strong>example:</strong>
             * <p>Phone</p>
             */
            public Builder channels(String channels) {
                this.channels = channels;
                return this;
            }

            /**
             * <p>The creation time. The value is a 10-digit UNIX timestamp, such as <code>1663573162</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>1663573162</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The details of the alert.</p>
             * 
             * <strong>example:</strong>
             * <p>Data integration synchronization task exception: Level: WARNING, DataWorks workspace name:** [Region: cn-shanghai], Task name:<strong>, Alert rule: Business latency, aggregator:avg [</strong>] for 5 minutes, service maybe abnormal</p>
             */
            public Builder detail(String detail) {
                this.detail = detail;
                return this;
            }

            /**
             * <p>The DDL statement of the destination table.</p>
             * 
             * <strong>example:</strong>
             * <p>alter table table2 ***</p>
             */
            public Builder dstSql(String dstSql) {
                this.dstSql = dstSql;
                return this;
            }

            /**
             * <p>The name of the destination table.</p>
             * 
             * <strong>example:</strong>
             * <p>table2</p>
             */
            public Builder dstTable(String dstTable) {
                this.dstTable = dstTable;
                return this;
            }

            /**
             * <p>The error log of the failover.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-05-29 15:11:31,377 [main] INFO com.<em>.<strong>.di.core.metrics.:21 []  {</strong></em><em>} 
             * 2024-05-29 15:11:31,384 [main] INFO <em>.aliyun.</em>.di.</em>.<em>.metrics.</em>:27 [] - Open MarioDiReporter 
             * 2024-05-29 15:11:33,248 [flink-akka.<em>.</em>-dispatcher-17] INFO</p>
             */
            public Builder failoverMessage(String failoverMessage) {
                this.failoverMessage = failoverMessage;
                return this;
            }

            /**
             * <p>The unique ID of the event.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The severity of the alert. Valid values: Warning and Critical.</p>
             * 
             * <strong>example:</strong>
             * <p>Warning</p>
             */
            public Builder severity(String severity) {
                this.severity = severity;
                return this;
            }

            /**
             * <p>The DDL statement of the source table.</p>
             * 
             * <strong>example:</strong>
             * <p>alter table table1 ***</p>
             */
            public Builder srcSql(String srcSql) {
                this.srcSql = srcSql;
                return this;
            }

            /**
             * <p>The name of the source table.</p>
             * 
             * <strong>example:</strong>
             * <p>table1</p>
             */
            public Builder srcTable(String srcTable) {
                this.srcTable = srcTable;
                return this;
            }

            /**
             * <p>The sending status of the alert. Valid values: Success, Fail, and Silence.</p>
             * 
             * <strong>example:</strong>
             * <p>Success</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The alert event type. Valid values:</p>
             * <ul>
             * <li>Heartbeat: Task heartbeat alert.</li>
             * <li>Delay: Task latency alert.</li>
             * <li>FailoverCount: Failover count alert.</li>
             * <li>DdlReport: DDL notification.</li>
             * <li>ResourceUtilization: Resource group utilization.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Delay</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public DIJobEvent build() {
                return new DIJobEvent(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDIJobEventsResponseBody} extends {@link TeaModel}
     *
     * <p>ListDIJobEventsResponseBody</p>
     */
    public static class PagingInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DIJobEvent")
        private java.util.List<DIJobEvent> DIJobEvent;

        @com.aliyun.core.annotation.NameInMap("PageNumber")
        private Long pageNumber;

        @com.aliyun.core.annotation.NameInMap("PageSize")
        private Long pageSize;

        @com.aliyun.core.annotation.NameInMap("TotalCount")
        private Long totalCount;

        private PagingInfo(Builder builder) {
            this.DIJobEvent = builder.DIJobEvent;
            this.pageNumber = builder.pageNumber;
            this.pageSize = builder.pageSize;
            this.totalCount = builder.totalCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PagingInfo create() {
            return builder().build();
        }

        /**
         * @return DIJobEvent
         */
        public java.util.List<DIJobEvent> getDIJobEvent() {
            return this.DIJobEvent;
        }

        /**
         * @return pageNumber
         */
        public Long getPageNumber() {
            return this.pageNumber;
        }

        /**
         * @return pageSize
         */
        public Long getPageSize() {
            return this.pageSize;
        }

        /**
         * @return totalCount
         */
        public Long getTotalCount() {
            return this.totalCount;
        }

        public static final class Builder {
            private java.util.List<DIJobEvent> DIJobEvent; 
            private Long pageNumber; 
            private Long pageSize; 
            private Long totalCount; 

            private Builder() {
            } 

            private Builder(PagingInfo model) {
                this.DIJobEvent = model.DIJobEvent;
                this.pageNumber = model.pageNumber;
                this.pageSize = model.pageSize;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The array of events.</p>
             */
            public Builder DIJobEvent(java.util.List<DIJobEvent> DIJobEvent) {
                this.DIJobEvent = DIJobEvent;
                return this;
            }

            /**
             * <p>The page number of the returned data.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder pageNumber(Long pageNumber) {
                this.pageNumber = pageNumber;
                return this;
            }

            /**
             * <p>The number of entries per page.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder pageSize(Long pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * <p>The total number of entries that meet the conditions.</p>
             * 
             * <strong>example:</strong>
             * <p>2524</p>
             */
            public Builder totalCount(Long totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            public PagingInfo build() {
                return new PagingInfo(this);
            } 

        } 

    }
}
