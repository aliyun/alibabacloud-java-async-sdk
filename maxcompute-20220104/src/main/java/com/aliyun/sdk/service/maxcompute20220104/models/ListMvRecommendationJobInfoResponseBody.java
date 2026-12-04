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
 * {@link ListMvRecommendationJobInfoResponseBody} extends {@link TeaModel}
 *
 * <p>ListMvRecommendationJobInfoResponseBody</p>
 */
public class ListMvRecommendationJobInfoResponseBody extends TeaModel {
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

    private ListMvRecommendationJobInfoResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListMvRecommendationJobInfoResponseBody create() {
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

        private Builder(ListMvRecommendationJobInfoResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The jobs that may benefit from the recommendation and the pagination information.</p>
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
         * <p>The unique ID of the API request. You can use this ID to troubleshoot API call issues.</p>
         * 
         * <strong>example:</strong>
         * <p>0be3e0aa16667684362147582e038f</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListMvRecommendationJobInfoResponseBody build() {
            return new ListMvRecommendationJobInfoResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListMvRecommendationJobInfoResponseBody} extends {@link TeaModel}
     *
     * <p>ListMvRecommendationJobInfoResponseBody</p>
     */
    public static class MvRecommendationJobInfoList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("executeSeconds")
        private Long executeSeconds;

        @com.aliyun.core.annotation.NameInMap("extNodeId")
        private String extNodeId;

        @com.aliyun.core.annotation.NameInMap("extTaskId")
        private String extTaskId;

        @com.aliyun.core.annotation.NameInMap("id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("instId")
        private String instId;

        @com.aliyun.core.annotation.NameInMap("owner")
        private String owner;

        @com.aliyun.core.annotation.NameInMap("project")
        private String project;

        @com.aliyun.core.annotation.NameInMap("query")
        private String query;

        @com.aliyun.core.annotation.NameInMap("startTime")
        private String startTime;

        private MvRecommendationJobInfoList(Builder builder) {
            this.executeSeconds = builder.executeSeconds;
            this.extNodeId = builder.extNodeId;
            this.extTaskId = builder.extTaskId;
            this.id = builder.id;
            this.instId = builder.instId;
            this.owner = builder.owner;
            this.project = builder.project;
            this.query = builder.query;
            this.startTime = builder.startTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MvRecommendationJobInfoList create() {
            return builder().build();
        }

        /**
         * @return executeSeconds
         */
        public Long getExecuteSeconds() {
            return this.executeSeconds;
        }

        /**
         * @return extNodeId
         */
        public String getExtNodeId() {
            return this.extNodeId;
        }

        /**
         * @return extTaskId
         */
        public String getExtTaskId() {
            return this.extTaskId;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return instId
         */
        public String getInstId() {
            return this.instId;
        }

        /**
         * @return owner
         */
        public String getOwner() {
            return this.owner;
        }

        /**
         * @return project
         */
        public String getProject() {
            return this.project;
        }

        /**
         * @return query
         */
        public String getQuery() {
            return this.query;
        }

        /**
         * @return startTime
         */
        public String getStartTime() {
            return this.startTime;
        }

        public static final class Builder {
            private Long executeSeconds; 
            private String extNodeId; 
            private String extTaskId; 
            private String id; 
            private String instId; 
            private String owner; 
            private String project; 
            private String query; 
            private String startTime; 

            private Builder() {
            } 

            private Builder(MvRecommendationJobInfoList model) {
                this.executeSeconds = model.executeSeconds;
                this.extNodeId = model.extNodeId;
                this.extTaskId = model.extTaskId;
                this.id = model.id;
                this.instId = model.instId;
                this.owner = model.owner;
                this.project = model.project;
                this.query = model.query;
                this.startTime = model.startTime;
            } 

            /**
             * <p>The execution duration of the job, in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>120</p>
             */
            public Builder executeSeconds(Long executeSeconds) {
                this.executeSeconds = executeSeconds;
                return this;
            }

            /**
             * <p>The node ID in the external scheduling system.</p>
             * 
             * <strong>example:</strong>
             * <p>12345678</p>
             */
            public Builder extNodeId(String extNodeId) {
                this.extNodeId = extNodeId;
                return this;
            }

            /**
             * <p>The task ID in the external scheduling system.</p>
             * 
             * <strong>example:</strong>
             * <p>87654321</p>
             */
            public Builder extTaskId(String extTaskId) {
                this.extTaskId = extTaskId;
                return this;
            }

            /**
             * <p>The ID of the materialized view recommendation. You can obtain the ID from the recommendation list.</p>
             * 
             * <strong>example:</strong>
             * <p>a7b1d9e0f43c25a8</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The ID of the job instance associated with the recommendation.</p>
             * 
             * <strong>example:</strong>
             * <p>20261120000000000g1a2b3c4</p>
             */
            public Builder instId(String instId) {
                this.instId = instId;
                return this;
            }

            /**
             * <p>The name of the user to whom the job belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>example_owner</p>
             */
            public Builder owner(String owner) {
                this.owner = owner;
                return this;
            }

            /**
             * <p>The name of the MaxCompute project.</p>
             * 
             * <strong>example:</strong>
             * <p>example_project</p>
             */
            public Builder project(String project) {
                this.project = project;
                return this;
            }

            /**
             * <p>The SQL statement executed by the job.</p>
             * 
             * <strong>example:</strong>
             * <p>SELECT SUM(amount) FROM sales</p>
             */
            public Builder query(String query) {
                this.query = query;
                return this;
            }

            /**
             * <p>The start time of the job. The time is returned in the yyyy-MM-dd HH:mm:ss format and can include fractional seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-20 08:30:12.0</p>
             */
            public Builder startTime(String startTime) {
                this.startTime = startTime;
                return this;
            }

            public MvRecommendationJobInfoList build() {
                return new MvRecommendationJobInfoList(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListMvRecommendationJobInfoResponseBody} extends {@link TeaModel}
     *
     * <p>ListMvRecommendationJobInfoResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("mvRecommendationJobInfoList")
        private java.util.List<MvRecommendationJobInfoList> mvRecommendationJobInfoList;

        @com.aliyun.core.annotation.NameInMap("pageNumber")
        private Long pageNumber;

        @com.aliyun.core.annotation.NameInMap("pageSize")
        private Long pageSize;

        @com.aliyun.core.annotation.NameInMap("totalCount")
        private Long totalCount;

        private Data(Builder builder) {
            this.mvRecommendationJobInfoList = builder.mvRecommendationJobInfoList;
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
         * @return mvRecommendationJobInfoList
         */
        public java.util.List<MvRecommendationJobInfoList> getMvRecommendationJobInfoList() {
            return this.mvRecommendationJobInfoList;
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
            private java.util.List<MvRecommendationJobInfoList> mvRecommendationJobInfoList; 
            private Long pageNumber; 
            private Long pageSize; 
            private Long totalCount; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.mvRecommendationJobInfoList = model.mvRecommendationJobInfoList;
                this.pageNumber = model.pageNumber;
                this.pageSize = model.pageSize;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The details of the jobs associated with the materialized view recommendation.</p>
             */
            public Builder mvRecommendationJobInfoList(java.util.List<MvRecommendationJobInfoList> mvRecommendationJobInfoList) {
                this.mvRecommendationJobInfoList = mvRecommendationJobInfoList;
                return this;
            }

            /**
             * <p>The current page number.</p>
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
             * <p>The total number of records that meet the query conditions.</p>
             * 
             * <strong>example:</strong>
             * <p>12</p>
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
