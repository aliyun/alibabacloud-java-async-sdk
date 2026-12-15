// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link PutLogStoreConfigRequest} extends {@link RequestModel}
 *
 * <p>PutLogStoreConfigRequest</p>
 */
public class PutLogStoreConfigRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("project")
    private String project;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("logstore")
    @com.aliyun.core.annotation.Validation(required = true)
    private String logstore;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("clientIpHeaders")
    private java.util.List<String> clientIpHeaders;

    private PutLogStoreConfigRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.logstore = builder.logstore;
        this.clientIpHeaders = builder.clientIpHeaders;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static PutLogStoreConfigRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return project
     */
    public String getProject() {
        return this.project;
    }

    /**
     * @return logstore
     */
    public String getLogstore() {
        return this.logstore;
    }

    /**
     * @return clientIpHeaders
     */
    public java.util.List<String> getClientIpHeaders() {
        return this.clientIpHeaders;
    }

    public static final class Builder extends Request.Builder<PutLogStoreConfigRequest, Builder> {
        private String project; 
        private String logstore; 
        private java.util.List<String> clientIpHeaders; 

        private Builder() {
            super();
        } 

        private Builder(PutLogStoreConfigRequest request) {
            super(request);
            this.project = request.project;
            this.logstore = request.logstore;
            this.clientIpHeaders = request.clientIpHeaders;
        } 

        /**
         * <p>The name of the project.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ali-test-project</p>
         */
        public Builder project(String project) {
            this.putHostParameter("project", project);
            this.project = project;
            return this;
        }

        /**
         * <p>The name of the Logstore.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ali-test-logstore</p>
         */
        public Builder logstore(String logstore) {
            this.putPathParameter("logstore", logstore);
            this.logstore = logstore;
            return this;
        }

        /**
         * <p>The header keys used to extract the source IP address when writing to the Logstore. The order of the keys is sensitive, but the case is insensitive. After configuration, you must enable the appendMeta feature of the Logstore to record the source public IP address for the configuration to take effect. The IP address is extracted from the request headers based on the configured keys and added to the log tags.</p>
         */
        public Builder clientIpHeaders(java.util.List<String> clientIpHeaders) {
            this.putBodyParameter("clientIpHeaders", clientIpHeaders);
            this.clientIpHeaders = clientIpHeaders;
            return this;
        }

        @Override
        public PutLogStoreConfigRequest build() {
            return new PutLogStoreConfigRequest(this);
        } 

    } 

}
