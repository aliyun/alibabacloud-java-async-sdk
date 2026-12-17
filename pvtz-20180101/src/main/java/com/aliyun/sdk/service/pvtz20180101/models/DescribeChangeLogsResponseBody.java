// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.pvtz20180101.models;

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
 * {@link DescribeChangeLogsResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeChangeLogsResponseBody</p>
 */
public class DescribeChangeLogsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ChangeLogs")
    private ChangeLogs changeLogs;

    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalItems")
    private Integer totalItems;

    @com.aliyun.core.annotation.NameInMap("TotalPages")
    private Integer totalPages;

    private DescribeChangeLogsResponseBody(Builder builder) {
        this.changeLogs = builder.changeLogs;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.totalItems = builder.totalItems;
        this.totalPages = builder.totalPages;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeChangeLogsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return changeLogs
     */
    public ChangeLogs getChangeLogs() {
        return this.changeLogs;
    }

    /**
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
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
     * @return totalItems
     */
    public Integer getTotalItems() {
        return this.totalItems;
    }

    /**
     * @return totalPages
     */
    public Integer getTotalPages() {
        return this.totalPages;
    }

    public static final class Builder {
        private ChangeLogs changeLogs; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String requestId; 
        private Integer totalItems; 
        private Integer totalPages; 

        private Builder() {
        } 

        private Builder(DescribeChangeLogsResponseBody model) {
            this.changeLogs = model.changeLogs;
            this.pageNumber = model.pageNumber;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.totalItems = model.totalItems;
            this.totalPages = model.totalPages;
        } 

        /**
         * ChangeLogs.
         */
        public Builder changeLogs(ChangeLogs changeLogs) {
            this.changeLogs = changeLogs;
            return this;
        }

        /**
         * <p>The current page number of the returned data.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries returned per page.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The unique request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>F0FCB52A-D512-41A0-8595-40234EDCFD8B</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of log entries.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder totalItems(Integer totalItems) {
            this.totalItems = totalItems;
            return this;
        }

        /**
         * <p>The total number of pages.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder totalPages(Integer totalPages) {
            this.totalPages = totalPages;
            return this;
        }

        public DescribeChangeLogsResponseBody build() {
            return new DescribeChangeLogsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeChangeLogsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeChangeLogsResponseBody</p>
     */
    public static class ChangeLog extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Content")
        private String content;

        @com.aliyun.core.annotation.NameInMap("CreatorId")
        private String creatorId;

        @com.aliyun.core.annotation.NameInMap("CreatorSubType")
        private String creatorSubType;

        @com.aliyun.core.annotation.NameInMap("CreatorType")
        private String creatorType;

        @com.aliyun.core.annotation.NameInMap("CreatorUserId")
        private String creatorUserId;

        @com.aliyun.core.annotation.NameInMap("EntityId")
        private String entityId;

        @com.aliyun.core.annotation.NameInMap("EntityName")
        private String entityName;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("OperAction")
        private String operAction;

        @com.aliyun.core.annotation.NameInMap("OperIp")
        private String operIp;

        @com.aliyun.core.annotation.NameInMap("OperObject")
        private String operObject;

        @com.aliyun.core.annotation.NameInMap("OperTime")
        private String operTime;

        @com.aliyun.core.annotation.NameInMap("OperTimestamp")
        private Long operTimestamp;

        private ChangeLog(Builder builder) {
            this.content = builder.content;
            this.creatorId = builder.creatorId;
            this.creatorSubType = builder.creatorSubType;
            this.creatorType = builder.creatorType;
            this.creatorUserId = builder.creatorUserId;
            this.entityId = builder.entityId;
            this.entityName = builder.entityName;
            this.id = builder.id;
            this.operAction = builder.operAction;
            this.operIp = builder.operIp;
            this.operObject = builder.operObject;
            this.operTime = builder.operTime;
            this.operTimestamp = builder.operTimestamp;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ChangeLog create() {
            return builder().build();
        }

        /**
         * @return content
         */
        public String getContent() {
            return this.content;
        }

        /**
         * @return creatorId
         */
        public String getCreatorId() {
            return this.creatorId;
        }

        /**
         * @return creatorSubType
         */
        public String getCreatorSubType() {
            return this.creatorSubType;
        }

        /**
         * @return creatorType
         */
        public String getCreatorType() {
            return this.creatorType;
        }

        /**
         * @return creatorUserId
         */
        public String getCreatorUserId() {
            return this.creatorUserId;
        }

        /**
         * @return entityId
         */
        public String getEntityId() {
            return this.entityId;
        }

        /**
         * @return entityName
         */
        public String getEntityName() {
            return this.entityName;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return operAction
         */
        public String getOperAction() {
            return this.operAction;
        }

        /**
         * @return operIp
         */
        public String getOperIp() {
            return this.operIp;
        }

        /**
         * @return operObject
         */
        public String getOperObject() {
            return this.operObject;
        }

        /**
         * @return operTime
         */
        public String getOperTime() {
            return this.operTime;
        }

        /**
         * @return operTimestamp
         */
        public Long getOperTimestamp() {
            return this.operTimestamp;
        }

        public static final class Builder {
            private String content; 
            private String creatorId; 
            private String creatorSubType; 
            private String creatorType; 
            private String creatorUserId; 
            private String entityId; 
            private String entityName; 
            private Long id; 
            private String operAction; 
            private String operIp; 
            private String operObject; 
            private String operTime; 
            private Long operTimestamp; 

            private Builder() {
            } 

            private Builder(ChangeLog model) {
                this.content = model.content;
                this.creatorId = model.creatorId;
                this.creatorSubType = model.creatorSubType;
                this.creatorType = model.creatorType;
                this.creatorUserId = model.creatorUserId;
                this.entityId = model.entityId;
                this.entityName = model.entityName;
                this.id = model.id;
                this.operAction = model.operAction;
                this.operIp = model.operIp;
                this.operObject = model.operObject;
                this.operTime = model.operTime;
                this.operTimestamp = model.operTimestamp;
            } 

            /**
             * Content.
             */
            public Builder content(String content) {
                this.content = content;
                return this;
            }

            /**
             * CreatorId.
             */
            public Builder creatorId(String creatorId) {
                this.creatorId = creatorId;
                return this;
            }

            /**
             * CreatorSubType.
             */
            public Builder creatorSubType(String creatorSubType) {
                this.creatorSubType = creatorSubType;
                return this;
            }

            /**
             * CreatorType.
             */
            public Builder creatorType(String creatorType) {
                this.creatorType = creatorType;
                return this;
            }

            /**
             * CreatorUserId.
             */
            public Builder creatorUserId(String creatorUserId) {
                this.creatorUserId = creatorUserId;
                return this;
            }

            /**
             * EntityId.
             */
            public Builder entityId(String entityId) {
                this.entityId = entityId;
                return this;
            }

            /**
             * EntityName.
             */
            public Builder entityName(String entityName) {
                this.entityName = entityName;
                return this;
            }

            /**
             * Id.
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * OperAction.
             */
            public Builder operAction(String operAction) {
                this.operAction = operAction;
                return this;
            }

            /**
             * OperIp.
             */
            public Builder operIp(String operIp) {
                this.operIp = operIp;
                return this;
            }

            /**
             * OperObject.
             */
            public Builder operObject(String operObject) {
                this.operObject = operObject;
                return this;
            }

            /**
             * OperTime.
             */
            public Builder operTime(String operTime) {
                this.operTime = operTime;
                return this;
            }

            /**
             * OperTimestamp.
             */
            public Builder operTimestamp(Long operTimestamp) {
                this.operTimestamp = operTimestamp;
                return this;
            }

            public ChangeLog build() {
                return new ChangeLog(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeChangeLogsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeChangeLogsResponseBody</p>
     */
    public static class ChangeLogs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ChangeLog")
        private java.util.List<ChangeLog> changeLog;

        private ChangeLogs(Builder builder) {
            this.changeLog = builder.changeLog;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ChangeLogs create() {
            return builder().build();
        }

        /**
         * @return changeLog
         */
        public java.util.List<ChangeLog> getChangeLog() {
            return this.changeLog;
        }

        public static final class Builder {
            private java.util.List<ChangeLog> changeLog; 

            private Builder() {
            } 

            private Builder(ChangeLogs model) {
                this.changeLog = model.changeLog;
            } 

            /**
             * ChangeLog.
             */
            public Builder changeLog(java.util.List<ChangeLog> changeLog) {
                this.changeLog = changeLog;
                return this;
            }

            public ChangeLogs build() {
                return new ChangeLogs(this);
            } 

        } 

    }
}
