// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link ListAutoClusterJobInfoResponseBody} extends {@link TeaModel}
 *
 * <p>ListAutoClusterJobInfoResponseBody</p>
 */
public class ListAutoClusterJobInfoResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("errorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("errorMsg")
    private String errorMsg;

    @com.aliyun.core.annotation.NameInMap("httpCode")
    private Integer httpCode;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private ListAutoClusterJobInfoResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAutoClusterJobInfoResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return errorCode
     */
    public String getErrorCode() {
        return this.errorCode;
    }

    /**
     * @return errorMsg
     */
    public String getErrorMsg() {
        return this.errorMsg;
    }

    /**
     * @return httpCode
     */
    public Integer getHttpCode() {
        return this.httpCode;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Data data; 
        private String errorCode; 
        private String errorMsg; 
        private Integer httpCode; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListAutoClusterJobInfoResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The query results of the actual benefits of auto-clustering by job signature.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error code returned when the request fails.</p>
         * 
         * <strong>example:</strong>
         * <p>InvalidArgument</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The error message returned when the request fails.</p>
         * 
         * <strong>example:</strong>
         * <p>The specified parameter is invalid.</p>
         */
        public Builder errorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }

        /**
         * <p>The HTTP status code of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpCode(Integer httpCode) {
            this.httpCode = httpCode;
            return this;
        }

        /**
         * <p>The unique identifier of the API request. Provide this identifier when troubleshooting issues.</p>
         * 
         * <strong>example:</strong>
         * <p>0be3e0aa16667684362147582e038f</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListAutoClusterJobInfoResponseBody build() {
            return new ListAutoClusterJobInfoResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListAutoClusterJobInfoResponseBody} extends {@link TeaModel}
     *
     * <p>ListAutoClusterJobInfoResponseBody</p>
     */
    public static class AutoClusterJobList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("extNodeId")
        @Deprecated
        private String extNodeId;

        @com.aliyun.core.annotation.NameInMap("instId")
        @Deprecated
        private String instId;

        @com.aliyun.core.annotation.NameInMap("priority")
        @Deprecated
        private Integer priority;

        @com.aliyun.core.annotation.NameInMap("project")
        @Deprecated
        private String project;

        @com.aliyun.core.annotation.NameInMap("savedCu")
        private Double savedCu;

        @com.aliyun.core.annotation.NameInMap("savedShuffle")
        private Double savedShuffle;

        @com.aliyun.core.annotation.NameInMap("savedTime")
        private Double savedTime;

        @com.aliyun.core.annotation.NameInMap("signature")
        private String signature;

        private AutoClusterJobList(Builder builder) {
            this.extNodeId = builder.extNodeId;
            this.instId = builder.instId;
            this.priority = builder.priority;
            this.project = builder.project;
            this.savedCu = builder.savedCu;
            this.savedShuffle = builder.savedShuffle;
            this.savedTime = builder.savedTime;
            this.signature = builder.signature;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AutoClusterJobList create() {
            return builder().build();
        }

        /**
         * @return extNodeId
         */
        public String getExtNodeId() {
            return this.extNodeId;
        }

        /**
         * @return instId
         */
        public String getInstId() {
            return this.instId;
        }

        /**
         * @return priority
         */
        public Integer getPriority() {
            return this.priority;
        }

        /**
         * @return project
         */
        public String getProject() {
            return this.project;
        }

        /**
         * @return savedCu
         */
        public Double getSavedCu() {
            return this.savedCu;
        }

        /**
         * @return savedShuffle
         */
        public Double getSavedShuffle() {
            return this.savedShuffle;
        }

        /**
         * @return savedTime
         */
        public Double getSavedTime() {
            return this.savedTime;
        }

        /**
         * @return signature
         */
        public String getSignature() {
            return this.signature;
        }

        public static final class Builder {
            private String extNodeId; 
            private String instId; 
            private Integer priority; 
            private String project; 
            private Double savedCu; 
            private Double savedShuffle; 
            private Double savedTime; 
            private String signature; 

            private Builder() {
            } 

            private Builder(AutoClusterJobList model) {
                this.extNodeId = model.extNodeId;
                this.instId = model.instId;
                this.priority = model.priority;
                this.project = model.project;
                this.savedCu = model.savedCu;
                this.savedShuffle = model.savedShuffle;
                this.savedTime = model.savedTime;
                this.signature = model.signature;
            } 

            /**
             * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on this field. The example is provided only to illustrate the data type.</p>
             * 
             * <strong>example:</strong>
             * <p>10293847</p>
             */
            public Builder extNodeId(String extNodeId) {
                this.extNodeId = extNodeId;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on this field. The example is provided only to illustrate the data type.</p>
             * 
             * <strong>example:</strong>
             * <p>20261014010101234a1b2c3d4</p>
             */
            public Builder instId(String instId) {
                this.instId = instId;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on this field. The example is provided only to illustrate the data type.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder priority(Integer priority) {
                this.priority = priority;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong> This field is deprecated and is no longer returned. Do not rely on this field. The example is provided only to illustrate the data type.</p>
             * 
             * <strong>example:</strong>
             * <p>analytics_prod</p>
             */
            public Builder project(String project) {
                this.project = project;
                return this;
            }

            /**
             * <p>The compute resources saved by auto-clustering, in CU hours.</p>
             * 
             * <strong>example:</strong>
             * <p>12.5</p>
             */
            public Builder savedCu(Double savedCu) {
                this.savedCu = savedCu;
                return this;
            }

            /**
             * <p>The shuffle data volume saved by auto-clustering, in GB.</p>
             * 
             * <strong>example:</strong>
             * <p>9.75</p>
             */
            public Builder savedShuffle(Double savedShuffle) {
                this.savedShuffle = savedShuffle;
                return this;
            }

            /**
             * <p>The job duration saved by auto-clustering, in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>18.25</p>
             */
            public Builder savedTime(Double savedTime) {
                this.savedTime = savedTime;
                return this;
            }

            /**
             * <p>The job signature, which is used to identify similar jobs.</p>
             * 
             * <strong>example:</strong>
             * <p>f3b45d318fa2c4fc6d25e167c2f48563</p>
             */
            public Builder signature(String signature) {
                this.signature = signature;
                return this;
            }

            public AutoClusterJobList build() {
                return new AutoClusterJobList(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListAutoClusterJobInfoResponseBody} extends {@link TeaModel}
     *
     * <p>ListAutoClusterJobInfoResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("autoClusterJobList")
        private java.util.List<AutoClusterJobList> autoClusterJobList;

        @com.aliyun.core.annotation.NameInMap("pageNumber")
        private Long pageNumber;

        @com.aliyun.core.annotation.NameInMap("pageSize")
        private Long pageSize;

        @com.aliyun.core.annotation.NameInMap("totalCount")
        private Long totalCount;

        private Data(Builder builder) {
            this.autoClusterJobList = builder.autoClusterJobList;
            this.pageNumber = builder.pageNumber;
            this.pageSize = builder.pageSize;
            this.totalCount = builder.totalCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return autoClusterJobList
         */
        public java.util.List<AutoClusterJobList> getAutoClusterJobList() {
            return this.autoClusterJobList;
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
            private java.util.List<AutoClusterJobList> autoClusterJobList; 
            private Long pageNumber; 
            private Long pageSize; 
            private Long totalCount; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.autoClusterJobList = model.autoClusterJobList;
                this.pageNumber = model.pageNumber;
                this.pageSize = model.pageSize;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The list of job benefit records on the current page.</p>
             */
            public Builder autoClusterJobList(java.util.List<AutoClusterJobList> autoClusterJobList) {
                this.autoClusterJobList = autoClusterJobList;
                return this;
            }

            /**
             * <p>The page number. Pages start from 1. Default value: 1.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder pageNumber(Long pageNumber) {
                this.pageNumber = pageNumber;
                return this;
            }

            /**
             * <p>The number of entries per page. Default value: 10.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder pageSize(Long pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * <p>The total number of records that match the current query conditions.</p>
             * 
             * <strong>example:</strong>
             * <p>32</p>
             */
            public Builder totalCount(Long totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
