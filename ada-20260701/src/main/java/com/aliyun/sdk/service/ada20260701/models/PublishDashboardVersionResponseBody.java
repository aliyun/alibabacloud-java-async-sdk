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
 * {@link PublishDashboardVersionResponseBody} extends {@link TeaModel}
 *
 * <p>PublishDashboardVersionResponseBody</p>
 */
public class PublishDashboardVersionResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Revision")
    private String revision;

    private PublishDashboardVersionResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.revision = builder.revision;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static PublishDashboardVersionResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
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
    public String getRevision() {
        return this.revision;
    }

    public static final class Builder {
        private String requestId; 
        private String revision; 

        private Builder() {
        } 

        private Builder(PublishDashboardVersionResponseBody model) {
            this.requestId = model.requestId;
            this.revision = model.revision;
        } 

        /**
         * <p>The unique identity of the request. This ID is used for Tracing Analysis and troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>0A1B2C3D-4E5F-6789-ABCD-EF0123456789</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The incremented Revision of the dashboard after a successful publish. Pass this value as ExpectedRevision in subsequent write operations.</p>
         * 
         * <strong>example:</strong>
         * <p>dash_0123456789abcdef0123456789abcdef.3</p>
         */
        public Builder revision(String revision) {
            this.revision = revision;
            return this;
        }

        public PublishDashboardVersionResponseBody build() {
            return new PublishDashboardVersionResponseBody(this);
        } 

    } 

}
