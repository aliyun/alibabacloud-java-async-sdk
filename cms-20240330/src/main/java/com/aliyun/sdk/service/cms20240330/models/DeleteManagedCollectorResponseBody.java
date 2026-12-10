// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link DeleteManagedCollectorResponseBody} extends {@link TeaModel}
 *
 * <p>DeleteManagedCollectorResponseBody</p>
 */
public class DeleteManagedCollectorResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("collectorId")
    private String collectorId;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("revision")
    private Long revision;

    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    private DeleteManagedCollectorResponseBody(Builder builder) {
        this.collectorId = builder.collectorId;
        this.requestId = builder.requestId;
        this.revision = builder.revision;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteManagedCollectorResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return collectorId
     */
    public String getCollectorId() {
        return this.collectorId;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return revision
     */
    public Long getRevision() {
        return this.revision;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    public static final class Builder {
        private String collectorId; 
        private String requestId; 
        private Long revision; 
        private String status; 

        private Builder() {
        } 

        private Builder(DeleteManagedCollectorResponseBody model) {
            this.collectorId = model.collectorId;
            this.requestId = model.requestId;
            this.revision = model.revision;
            this.status = model.status;
        } 

        /**
         * <p>The instance identity of the managed Collector. This value is returned by the create operation. Use the same instance identity for query, update, and delete operations.</p>
         * 
         * <strong>example:</strong>
         * <p>mc-0123456789abcdef0123456789abcdef</p>
         */
        public Builder collectorId(String collectorId) {
            this.collectorId = collectorId;
            return this;
        }

        /**
         * <p>The unique ID of the request, used to locate server-side requests and troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>473469C7-AA6F-4DC5-B3DB-A3DC0DE3C83E</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The instance revision number, which indicates the instance change revision accepted by the control plane. When updating the instance, pass the current value obtained from the query to expectedVersion.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder revision(Long revision) {
            this.revision = revision;
            return this;
        }

        /**
         * <p>Instance status of the instance. Valid values:</p>
         * <ul>
         * <li>Creating: The instance is being created.</li>
         * <li>Running: The instance is running.</li>
         * <li>Updating: The instance is being updated.</li>
         * <li>Failed: The instance failed.</li>
         * <li>Deleting: The instance is being deleted.</li>
         * <li>Deleted: The instance is deleted.
         * Instance status returned after an operation is accepted does not indicate that the asynchronous deployment or cleanup is complete.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Deleting</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public DeleteManagedCollectorResponseBody build() {
            return new DeleteManagedCollectorResponseBody(this);
        } 

    } 

}
