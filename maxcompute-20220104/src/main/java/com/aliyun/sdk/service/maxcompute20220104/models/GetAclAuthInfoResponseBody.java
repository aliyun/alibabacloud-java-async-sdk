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
 * {@link GetAclAuthInfoResponseBody} extends {@link TeaModel}
 *
 * <p>GetAclAuthInfoResponseBody</p>
 */
public class GetAclAuthInfoResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private GetAclAuthInfoResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAclAuthInfoResponseBody create() {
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
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Data data; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetAclAuthInfoResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The object permission check results and the total number of results.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The request ID, which can be used to locate server-side call logs.</p>
         * 
         * <strong>example:</strong>
         * <p>EFAB5AA9-394A-5B28-81FB-A32F03C4DD13</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetAclAuthInfoResponseBody build() {
            return new GetAclAuthInfoResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetAclAuthInfoResponseBody} extends {@link TeaModel}
     *
     * <p>GetAclAuthInfoResponseBody</p>
     */
    public static class Result extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("actionType")
        private String actionType;

        @com.aliyun.core.annotation.NameInMap("isGranted")
        private Boolean isGranted;

        @com.aliyun.core.annotation.NameInMap("objectName")
        private String objectName;

        @com.aliyun.core.annotation.NameInMap("objectType")
        private String objectType;

        private Result(Builder builder) {
            this.actionType = builder.actionType;
            this.isGranted = builder.isGranted;
            this.objectName = builder.objectName;
            this.objectType = builder.objectType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Result create() {
            return builder().build();
        }

        /**
         * @return actionType
         */
        public String getActionType() {
            return this.actionType;
        }

        /**
         * @return isGranted
         */
        public Boolean getIsGranted() {
            return this.isGranted;
        }

        /**
         * @return objectName
         */
        public String getObjectName() {
            return this.objectName;
        }

        /**
         * @return objectType
         */
        public String getObjectType() {
            return this.objectType;
        }

        public static final class Builder {
            private String actionType; 
            private Boolean isGranted; 
            private String objectName; 
            private String objectType; 

            private Builder() {
            } 

            private Builder(Result model) {
                this.actionType = model.actionType;
                this.isGranted = model.isGranted;
                this.objectName = model.objectName;
                this.objectType = model.objectType;
            } 

            /**
             * <p>The operation to be checked. Valid values: SELECT and DESCRIBE.</p>
             * 
             * <strong>example:</strong>
             * <p>SELECT</p>
             */
            public Builder actionType(String actionType) {
                this.actionType = actionType;
                return this;
            }

            /**
             * <p>Indicates whether the caller has the permissions for the specified operation. A value of true indicates that the caller is authorized. A value of false indicates that the caller is not authorized.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder isGranted(Boolean isGranted) {
                this.isGranted = isGranted;
                return this;
            }

            /**
             * <p>The name of the checked object.</p>
             * 
             * <strong>example:</strong>
             * <p>sales_daily</p>
             */
            public Builder objectName(String objectName) {
                this.objectName = objectName;
                return this;
            }

            /**
             * <p>The object type to be checked. Valid values: TABLE, FUNCTION, and RESOURCE.</p>
             * 
             * <strong>example:</strong>
             * <p>TABLE</p>
             */
            public Builder objectType(String objectType) {
                this.objectType = objectType;
                return this;
            }

            public Result build() {
                return new Result(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAclAuthInfoResponseBody} extends {@link TeaModel}
     *
     * <p>GetAclAuthInfoResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("pageNumber")
        private Long pageNumber;

        @com.aliyun.core.annotation.NameInMap("pageSize")
        private Long pageSize;

        @com.aliyun.core.annotation.NameInMap("result")
        private java.util.List<Result> result;

        @com.aliyun.core.annotation.NameInMap("totalCount")
        private Long totalCount;

        private Data(Builder builder) {
            this.pageNumber = builder.pageNumber;
            this.pageSize = builder.pageSize;
            this.result = builder.result;
            this.totalCount = builder.totalCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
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
         * @return result
         */
        public java.util.List<Result> getResult() {
            return this.result;
        }

        /**
         * @return totalCount
         */
        public Long getTotalCount() {
            return this.totalCount;
        }

        public static final class Builder {
            private Long pageNumber; 
            private Long pageSize; 
            private java.util.List<Result> result; 
            private Long totalCount; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.pageNumber = model.pageNumber;
                this.pageSize = model.pageSize;
                this.result = model.result;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The page number of the results, which is fixed to 1.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder pageNumber(Long pageNumber) {
                this.pageNumber = pageNumber;
                return this;
            }

            /**
             * <p>The number of objects returned for this permission check.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder pageSize(Long pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * <p>The list of permission check results for the specified objects.</p>
             */
            public Builder result(java.util.List<Result> result) {
                this.result = result;
                return this;
            }

            /**
             * <p>The total number of results returned for this permission check.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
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
