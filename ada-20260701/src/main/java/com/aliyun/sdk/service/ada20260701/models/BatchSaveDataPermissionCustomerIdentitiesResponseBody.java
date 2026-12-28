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
 * {@link BatchSaveDataPermissionCustomerIdentitiesResponseBody} extends {@link TeaModel}
 *
 * <p>BatchSaveDataPermissionCustomerIdentitiesResponseBody</p>
 */
public class BatchSaveDataPermissionCustomerIdentitiesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ClearedCount")
    private Integer clearedCount;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("SyncResult")
    private SyncResult syncResult;

    @com.aliyun.core.annotation.NameInMap("UnchangedCount")
    private Integer unchangedCount;

    @com.aliyun.core.annotation.NameInMap("UpdatedCount")
    private Integer updatedCount;

    private BatchSaveDataPermissionCustomerIdentitiesResponseBody(Builder builder) {
        this.clearedCount = builder.clearedCount;
        this.requestId = builder.requestId;
        this.success = builder.success;
        this.syncResult = builder.syncResult;
        this.unchangedCount = builder.unchangedCount;
        this.updatedCount = builder.updatedCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static BatchSaveDataPermissionCustomerIdentitiesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clearedCount
     */
    public Integer getClearedCount() {
        return this.clearedCount;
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
     * @return syncResult
     */
    public SyncResult getSyncResult() {
        return this.syncResult;
    }

    /**
     * @return unchangedCount
     */
    public Integer getUnchangedCount() {
        return this.unchangedCount;
    }

    /**
     * @return updatedCount
     */
    public Integer getUpdatedCount() {
        return this.updatedCount;
    }

    public static final class Builder {
        private Integer clearedCount; 
        private String requestId; 
        private Boolean success; 
        private SyncResult syncResult; 
        private Integer unchangedCount; 
        private Integer updatedCount; 

        private Builder() {
        } 

        private Builder(BatchSaveDataPermissionCustomerIdentitiesResponseBody model) {
            this.clearedCount = model.clearedCount;
            this.requestId = model.requestId;
            this.success = model.success;
            this.syncResult = model.syncResult;
            this.unchangedCount = model.unchangedCount;
            this.updatedCount = model.updatedCount;
        } 

        /**
         * <p>The cleared count. The number of records for which the existing binding relationship was cleared in this request.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder clearedCount(Integer clearedCount) {
            this.clearedCount = clearedCount;
            return this;
        }

        /**
         * <p>The request ID. The unique identifier of the request, used to correlate the request with server logs.</p>
         * 
         * <strong>example:</strong>
         * <p>0A1B2C3D-4E5F-6789-ABCD-EF0123456789</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The database synchronization result. The execution receipt for synchronizing the data to the managed identity mapping table of the current database after writing.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Synced&quot;:true,&quot;EngineUser&quot;:&quot;ada_u_01j8example001&quot;,&quot;Error&quot;:&quot;&quot;}</p>
         */
        public Builder syncResult(SyncResult syncResult) {
            this.syncResult = syncResult;
            return this;
        }

        /**
         * <p>The unchanged count. The number of records that were skipped because the target value was the same as the original value in this request.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder unchangedCount(Integer unchangedCount) {
            this.unchangedCount = unchangedCount;
            return this;
        }

        /**
         * <p>The updated count. The number of records for which the business system user ID was added or updated in this request.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder updatedCount(Integer updatedCount) {
            this.updatedCount = updatedCount;
            return this;
        }

        public BatchSaveDataPermissionCustomerIdentitiesResponseBody build() {
            return new BatchSaveDataPermissionCustomerIdentitiesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link BatchSaveDataPermissionCustomerIdentitiesResponseBody} extends {@link TeaModel}
     *
     * <p>BatchSaveDataPermissionCustomerIdentitiesResponseBody</p>
     */
    public static class SyncResult extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("EngineUser")
        private String engineUser;

        @com.aliyun.core.annotation.NameInMap("Error")
        private String error;

        @com.aliyun.core.annotation.NameInMap("Synced")
        private Boolean synced;

        private SyncResult(Builder builder) {
            this.engineUser = builder.engineUser;
            this.error = builder.error;
            this.synced = builder.synced;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SyncResult create() {
            return builder().build();
        }

        /**
         * @return engineUser
         */
        public String getEngineUser() {
            return this.engineUser;
        }

        /**
         * @return error
         */
        public String getError() {
            return this.error;
        }

        /**
         * @return synced
         */
        public Boolean getSynced() {
            return this.synced;
        }

        public static final class Builder {
            private String engineUser; 
            private String error; 
            private Boolean synced; 

            private Builder() {
            } 

            private Builder(SyncResult model) {
                this.engineUser = model.engineUser;
                this.error = model.error;
                this.synced = model.synced;
            } 

            /**
             * <p>The database execution account. The name of the database execution account involved in this synchronization. This can be an empty string during batch synchronization.</p>
             * 
             * <strong>example:</strong>
             * <p>ada_u_01j8example001</p>
             */
            public Builder engineUser(String engineUser) {
                this.engineUser = engineUser;
                return this;
            }

            /**
             * <p>The synchronization failure summary. The desensitized diagnostic summary when synchronization fails. This is an empty string when synchronization is successful.</p>
             * 
             * <strong>example:</strong>
             * <p>connection timeout</p>
             */
            public Builder error(String error) {
                this.error = error;
                return this;
            }

            /**
             * <p>Indicates whether the data was successfully synchronized to the managed identity mapping table of the current database.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder synced(Boolean synced) {
                this.synced = synced;
                return this;
            }

            public SyncResult build() {
                return new SyncResult(this);
            } 

        } 

    }
}
