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
 * {@link DescribeWebLockEventsResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeWebLockEventsResponseBody</p>
 */
public class DescribeWebLockEventsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Count")
    private Integer count;

    @com.aliyun.core.annotation.NameInMap("EventList")
    private java.util.List<EventList> eventList;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("Page")
    private Integer page;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private DescribeWebLockEventsResponseBody(Builder builder) {
        this.code = builder.code;
        this.count = builder.count;
        this.eventList = builder.eventList;
        this.message = builder.message;
        this.page = builder.page;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.success = builder.success;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeWebLockEventsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return count
     */
    public Integer getCount() {
        return this.count;
    }

    /**
     * @return eventList
     */
    public java.util.List<EventList> getEventList() {
        return this.eventList;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return page
     */
    public Integer getPage() {
        return this.page;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private String code; 
        private Integer count; 
        private java.util.List<EventList> eventList; 
        private String message; 
        private Integer page; 
        private Integer pageSize; 
        private String requestId; 
        private Boolean success; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(DescribeWebLockEventsResponseBody model) {
            this.code = model.code;
            this.count = model.count;
            this.eventList = model.eventList;
            this.message = model.message;
            this.page = model.page;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.success = model.success;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The result code. A value of <strong>200</strong> indicates success. Any other value indicates failure. You can use this field to identify the cause of the failure.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The number of events returned on the current page. This operation does not populate this field, and it is always empty. The example is provided only for reference. For the total number of events, see TotalCount.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder count(Integer count) {
            this.count = count;
            return this;
        }

        /**
         * <p>The list of web tamper-proofing events.</p>
         */
        public Builder eventList(java.util.List<EventList> eventList) {
            this.eventList = eventList;
            return this;
        }

        /**
         * <p>The detailed information about the error code.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The current page number returned during a paged query.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder page(Integer page) {
            this.page = page;
            return this;
        }

        /**
         * <p>The maximum number of entries returned per page during a paged query.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The ID of the request. The ID is generated by Alibaba Cloud and can be used to troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>3B3F3A90-46A5-4023-A2D8-D68B14262F96</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the call was successful. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: The call was successful.</li>
         * <li><strong>false</strong>: The call failed.</li>
         * </ul>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The total number of web tamper-proofing events.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public DescribeWebLockEventsResponseBody build() {
            return new DescribeWebLockEventsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeWebLockEventsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeWebLockEventsResponseBody</p>
     */
    public static class EventList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Count")
        private Long count;

        @com.aliyun.core.annotation.NameInMap("Ds")
        private Long ds;

        @com.aliyun.core.annotation.NameInMap("EventName")
        private String eventName;

        @com.aliyun.core.annotation.NameInMap("EventType")
        private String eventType;

        @com.aliyun.core.annotation.NameInMap("GmtEvent")
        private Long gmtEvent;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("InstanceName")
        private String instanceName;

        @com.aliyun.core.annotation.NameInMap("InternetIp")
        private String internetIp;

        @com.aliyun.core.annotation.NameInMap("IntranetIp")
        private String intranetIp;

        @com.aliyun.core.annotation.NameInMap("Level")
        private String level;

        @com.aliyun.core.annotation.NameInMap("Os")
        private String os;

        @com.aliyun.core.annotation.NameInMap("Path")
        private String path;

        @com.aliyun.core.annotation.NameInMap("ProcessName")
        private String processName;

        @com.aliyun.core.annotation.NameInMap("ProcessPath")
        private String processPath;

        @com.aliyun.core.annotation.NameInMap("ProcessStatus")
        private Integer processStatus;

        @com.aliyun.core.annotation.NameInMap("Solution")
        private String solution;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("Uuid")
        private String uuid;

        private EventList(Builder builder) {
            this.count = builder.count;
            this.ds = builder.ds;
            this.eventName = builder.eventName;
            this.eventType = builder.eventType;
            this.gmtEvent = builder.gmtEvent;
            this.id = builder.id;
            this.instanceName = builder.instanceName;
            this.internetIp = builder.internetIp;
            this.intranetIp = builder.intranetIp;
            this.level = builder.level;
            this.os = builder.os;
            this.path = builder.path;
            this.processName = builder.processName;
            this.processPath = builder.processPath;
            this.processStatus = builder.processStatus;
            this.solution = builder.solution;
            this.status = builder.status;
            this.uuid = builder.uuid;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static EventList create() {
            return builder().build();
        }

        /**
         * @return count
         */
        public Long getCount() {
            return this.count;
        }

        /**
         * @return ds
         */
        public Long getDs() {
            return this.ds;
        }

        /**
         * @return eventName
         */
        public String getEventName() {
            return this.eventName;
        }

        /**
         * @return eventType
         */
        public String getEventType() {
            return this.eventType;
        }

        /**
         * @return gmtEvent
         */
        public Long getGmtEvent() {
            return this.gmtEvent;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return instanceName
         */
        public String getInstanceName() {
            return this.instanceName;
        }

        /**
         * @return internetIp
         */
        public String getInternetIp() {
            return this.internetIp;
        }

        /**
         * @return intranetIp
         */
        public String getIntranetIp() {
            return this.intranetIp;
        }

        /**
         * @return level
         */
        public String getLevel() {
            return this.level;
        }

        /**
         * @return os
         */
        public String getOs() {
            return this.os;
        }

        /**
         * @return path
         */
        public String getPath() {
            return this.path;
        }

        /**
         * @return processName
         */
        public String getProcessName() {
            return this.processName;
        }

        /**
         * @return processPath
         */
        public String getProcessPath() {
            return this.processPath;
        }

        /**
         * @return processStatus
         */
        public Integer getProcessStatus() {
            return this.processStatus;
        }

        /**
         * @return solution
         */
        public String getSolution() {
            return this.solution;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return uuid
         */
        public String getUuid() {
            return this.uuid;
        }

        public static final class Builder {
            private Long count; 
            private Long ds; 
            private String eventName; 
            private String eventType; 
            private Long gmtEvent; 
            private Long id; 
            private String instanceName; 
            private String internetIp; 
            private String intranetIp; 
            private String level; 
            private String os; 
            private String path; 
            private String processName; 
            private String processPath; 
            private Integer processStatus; 
            private String solution; 
            private String status; 
            private String uuid; 

            private Builder() {
            } 

            private Builder(EventList model) {
                this.count = model.count;
                this.ds = model.ds;
                this.eventName = model.eventName;
                this.eventType = model.eventType;
                this.gmtEvent = model.gmtEvent;
                this.id = model.id;
                this.instanceName = model.instanceName;
                this.internetIp = model.internetIp;
                this.intranetIp = model.intranetIp;
                this.level = model.level;
                this.os = model.os;
                this.path = model.path;
                this.processName = model.processName;
                this.processPath = model.processPath;
                this.processStatus = model.processStatus;
                this.solution = model.solution;
                this.status = model.status;
                this.uuid = model.uuid;
            } 

            /**
             * <p>The number of attempts. This operation does not populate this field, and it is always empty. The example is provided only for reference.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder count(Long count) {
                this.count = count;
                return this;
            }

            /**
             * <p>The start time of the statistical window to which the event belongs. The event occurrence time is rounded down to the nearest 10 minutes. The value is a UNIX timestamp in milliseconds. This operation does not populate this field, and it is always empty. The example is provided only for reference.</p>
             * 
             * <strong>example:</strong>
             * <p>1657178400000</p>
             */
            public Builder ds(Long ds) {
                this.ds = ds;
                return this;
            }

            /**
             * <p>The name of the web tamper-proofing event. Valid values:</p>
             * <ul>
             * <li><strong>add</strong>: Abnormal file addition.</li>
             * <li><strong>modify</strong>: Abnormal file modification.</li>
             * <li><strong>delete</strong>: Abnormal file deletion.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>modify</p>
             */
            public Builder eventName(String eventName) {
                this.eventName = eventName;
                return this;
            }

            /**
             * <p>The protection mode. Valid values:</p>
             * <ul>
             * <li><strong>audit</strong>: Alert mode.</li>
             * <li><strong>web_lock</strong>: Block Mode.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>audit</p>
             */
            public Builder eventType(String eventType) {
                this.eventType = eventType;
                return this;
            }

            /**
             * <p>The latest time when the event occurred. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1657178400000</p>
             */
            public Builder gmtEvent(Long gmtEvent) {
                this.gmtEvent = gmtEvent;
                return this;
            }

            /**
             * <p>The ID of the event.</p>
             * 
             * <strong>example:</strong>
             * <p>3555953980</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The name of the asset instance.</p>
             * 
             * <strong>example:</strong>
             * <p>sql-test-001</p>
             */
            public Builder instanceName(String instanceName) {
                this.instanceName = instanceName;
                return this;
            }

            /**
             * <p>The public IP address of the affected asset instance.</p>
             * 
             * <strong>example:</strong>
             * <p>8.210.XX.XX</p>
             */
            public Builder internetIp(String internetIp) {
                this.internetIp = internetIp;
                return this;
            }

            /**
             * <p>The private IP address of the asset.</p>
             * 
             * <strong>example:</strong>
             * <p>172.25.XX.XX</p>
             */
            public Builder intranetIp(String intranetIp) {
                this.intranetIp = intranetIp;
                return this;
            }

            /**
             * <p>The vulnerability priority. Valid values:</p>
             * <ul>
             * <li><strong>medium</strong>: Medium-risk.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>medium</p>
             */
            public Builder level(String level) {
                this.level = level;
                return this;
            }

            /**
             * <p>The operating system of the asset instance. This operation does not populate this field, and it is always empty. The example is provided only for reference.</p>
             * 
             * <strong>example:</strong>
             * <p>Linux</p>
             */
            public Builder os(String os) {
                this.os = os;
                return this;
            }

            /**
             * <p>The absolute path of the tampered file.</p>
             * 
             * <strong>example:</strong>
             * <p>/home/admin/tomcat/aaa.log</p>
             */
            public Builder path(String path) {
                this.path = path;
                return this;
            }

            /**
             * <p>The name of the process. This operation does not populate this field, and it is always empty. The example is provided only for reference.</p>
             * 
             * <strong>example:</strong>
             * <p>cron</p>
             */
            public Builder processName(String processName) {
                this.processName = processName;
                return this;
            }

            /**
             * <p>The path of the process. This operation does not populate this field, and it is always empty. The example is provided only for reference.</p>
             * 
             * <strong>example:</strong>
             * <p>/usr/sbin/cron</p>
             */
            public Builder processPath(String processPath) {
                this.processPath = processPath;
                return this;
            }

            /**
             * <p>The whitelist status of the process. Valid values:</p>
             * <ul>
             * <li><strong>1</strong>: Added to whitelist.</li>
             * <li><strong>0</strong>: Not added to whitelist.
             * This operation does not populate this field, and it is always empty. The example is provided only for reference.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder processStatus(Integer processStatus) {
                this.processStatus = processStatus;
                return this;
            }

            /**
             * <p>The error code returned by the client when protection fails. If protection succeeds, an empty string is returned.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder solution(String solution) {
                this.solution = solution;
                return this;
            }

            /**
             * <p>The status. Valid values:</p>
             * <ul>
             * <li><strong>1</strong>: Not handled.</li>
             * <li><strong>2</strong>: Ignored.</li>
             * <li><strong>4</strong>: Offline.</li>
             * <li><strong>8</strong>: False positive.</li>
             * <li><strong>10</strong>: Added to whitelist.</li>
             * <li><strong>16</strong>: Handling.</li>
             * <li><strong>32</strong>: Defended.</li>
             * <li><strong>64</strong>: Invalidated.</li>
             * <li><strong>128</strong>: Deleted.</li>
             * <li><strong>512</strong>: Automatically handled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The UUID of the asset instance.</p>
             * 
             * <strong>example:</strong>
             * <p>49e25e0f-bb51-4a5a-a1b3-13a4ddaa****</p>
             */
            public Builder uuid(String uuid) {
                this.uuid = uuid;
                return this;
            }

            public EventList build() {
                return new EventList(this);
            } 

        } 

    }
}
