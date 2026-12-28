// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ada20260701.models;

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
 * {@link DeleteDataPermissionGranularityRowsResponseBody} extends {@link TeaModel}
 *
 * <p>DeleteDataPermissionGranularityRowsResponseBody</p>
 */
public class DeleteDataPermissionGranularityRowsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("DeletedCount")
    private Integer deletedCount;

    @com.aliyun.core.annotation.NameInMap("GranularityId")
    private String granularityId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private DeleteDataPermissionGranularityRowsResponseBody(Builder builder) {
        this.deletedCount = builder.deletedCount;
        this.granularityId = builder.granularityId;
        this.requestId = builder.requestId;
        this.success = builder.success;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteDataPermissionGranularityRowsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return deletedCount
     */
    public Integer getDeletedCount() {
        return this.deletedCount;
    }

    /**
     * @return granularityId
     */
    public String getGranularityId() {
        return this.granularityId;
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
        private Integer deletedCount; 
        private String granularityId; 
        private String requestId; 
        private Boolean success; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(DeleteDataPermissionGranularityRowsResponseBody model) {
            this.deletedCount = model.deletedCount;
            this.granularityId = model.granularityId;
            this.requestId = model.requestId;
            this.success = model.success;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The actual number of authorization rows deleted from the managed authorization table in this request.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder deletedCount(Integer deletedCount) {
            this.deletedCount = deletedCount;
            return this;
        }

        /**
         * <p>The unique identifier of the permission granularity corresponding to this deletion.</p>
         * 
         * <strong>example:</strong>
         * <p>dpgran_01j8example001</p>
         */
        public Builder granularityId(String granularityId) {
            this.granularityId = granularityId;
            return this;
        }

        /**
         * <p>The unique identifier of the request, which is used to associate the request with server logs.</p>
         * 
         * <strong>example:</strong>
         * <p>0A1B2C3D-4E5F-6789-ABCD-EF0123456789</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful. A value of true indicates success. If the request fails, an error response is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The total number of remaining authorization rows in the managed authorization table after this deletion.</p>
         * 
         * <strong>example:</strong>
         * <p>23</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public DeleteDataPermissionGranularityRowsResponseBody build() {
            return new DeleteDataPermissionGranularityRowsResponseBody(this);
        } 

    } 

}
