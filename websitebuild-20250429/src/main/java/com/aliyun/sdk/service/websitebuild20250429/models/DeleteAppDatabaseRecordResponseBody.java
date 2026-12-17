// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.websitebuild20250429.models;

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
 * {@link DeleteAppDatabaseRecordResponseBody} extends {@link TeaModel}
 *
 * <p>DeleteAppDatabaseRecordResponseBody</p>
 */
public class DeleteAppDatabaseRecordResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private DeleteAppDatabaseRecordResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteAppDatabaseRecordResponseBody create() {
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
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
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

    public static final class Builder {
        private String code; 
        private Data data; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(DeleteAppDatabaseRecordResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The error code returned when the request fails.</p>
         * 
         * <strong>example:</strong>
         * <p>SITE_ACCESS_DENIED</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The result of soft deleting the site content record.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error message returned when the request fails.</p>
         * 
         * <strong>example:</strong>
         * <p>No permission to access the target site</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The unique identifier of the request. You can use this ID for troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>2BF206B1-8ACB-48D1-9578-3BEF56881FC9</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful. For batch operations, also check the processing result of each record.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public DeleteAppDatabaseRecordResponseBody build() {
            return new DeleteAppDatabaseRecordResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DeleteAppDatabaseRecordResponseBody} extends {@link TeaModel}
     *
     * <p>DeleteAppDatabaseRecordResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AlreadyDeleted")
        private Boolean alreadyDeleted;

        @com.aliyun.core.annotation.NameInMap("Deleted")
        private Boolean deleted;

        @com.aliyun.core.annotation.NameInMap("DeletedAt")
        private String deletedAt;

        @com.aliyun.core.annotation.NameInMap("Id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("Revision")
        private Long revision;

        private Data(Builder builder) {
            this.alreadyDeleted = builder.alreadyDeleted;
            this.deleted = builder.deleted;
            this.deletedAt = builder.deletedAt;
            this.id = builder.id;
            this.revision = builder.revision;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return alreadyDeleted
         */
        public Boolean getAlreadyDeleted() {
            return this.alreadyDeleted;
        }

        /**
         * @return deleted
         */
        public Boolean getDeleted() {
            return this.deleted;
        }

        /**
         * @return deletedAt
         */
        public String getDeletedAt() {
            return this.deletedAt;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return revision
         */
        public Long getRevision() {
            return this.revision;
        }

        public static final class Builder {
            private Boolean alreadyDeleted; 
            private Boolean deleted; 
            private String deletedAt; 
            private String id; 
            private Long revision; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.alreadyDeleted = model.alreadyDeleted;
                this.deleted = model.deleted;
                this.deletedAt = model.deletedAt;
                this.id = model.id;
                this.revision = model.revision;
            } 

            /**
             * <p>Indicates whether the record was already soft-deleted before the request. Repeated deletions do not update the version or deletion time.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder alreadyDeleted(Boolean alreadyDeleted) {
                this.alreadyDeleted = alreadyDeleted;
                return this;
            }

            /**
             * <p>Indicates whether the soft delete operation is performed in the current request.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder deleted(Boolean deleted) {
                this.deleted = deleted;
                return this;
            }

            /**
             * <p>The time when the record was first soft-deleted.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-15T08:30:20Z</p>
             */
            public Builder deletedAt(String deletedAt) {
                this.deletedAt = deletedAt;
                return this;
            }

            /**
             * <p>The UUID of the processed record.</p>
             * 
             * <strong>example:</strong>
             * <p>c45ac3e8-e885-4b8f-91c9-b5b9a3103c21</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The version number of the record after the operation is completed. You can use this version number for the next version check.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder revision(Long revision) {
                this.revision = revision;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
