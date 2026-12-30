// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cas20200407.models;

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
 * {@link RevokeCertificateRequest} extends {@link RequestModel}
 *
 * <p>RevokeCertificateRequest</p>
 */
public class RevokeCertificateRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CertificateId")
    private Long certificateId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DryRun")
    private Boolean dryRun;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String instanceId;

    private RevokeCertificateRequest(Builder builder) {
        super(builder);
        this.certificateId = builder.certificateId;
        this.dryRun = builder.dryRun;
        this.instanceId = builder.instanceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RevokeCertificateRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return certificateId
     */
    public Long getCertificateId() {
        return this.certificateId;
    }

    /**
     * @return dryRun
     */
    public Boolean getDryRun() {
        return this.dryRun;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    public static final class Builder extends Request.Builder<RevokeCertificateRequest, Builder> {
        private Long certificateId; 
        private Boolean dryRun; 
        private String instanceId; 

        private Builder() {
            super();
        } 

        private Builder(RevokeCertificateRequest request) {
            super(request);
            this.certificateId = request.certificateId;
            this.dryRun = request.dryRun;
            this.instanceId = request.instanceId;
        } 

        /**
         * <p>The ID of the certificate to be revoked.</p>
         * 
         * <strong>example:</strong>
         * <p>51001</p>
         */
        public Builder certificateId(Long certificateId) {
            this.putQueryParameter("CertificateId", certificateId);
            this.certificateId = certificateId;
            return this;
        }

        /**
         * <p>Specifies whether to perform a dry run on the request. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Performs a dry run without reserving resources. The system checks whether all required parameters are specified, validates the request format, and checks business limits. If the check fails, the corresponding error is returned. If the check passes, the <code>DryRunOperation</code> error code is returned.</li>
         * <li><strong>false</strong> (default): Sends a regular request. If the check passes, an HTTP 2xx status code is returned and the operation is performed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder dryRun(Boolean dryRun) {
            this.putQueryParameter("DryRun", dryRun);
            this.dryRun = dryRun;
            return this;
        }

        /**
         * <p>The instance ID. This parameter only accepts V2.0 subscription certificate instances (certificates purchased from CAs such as DigiCert or GeoTrust, with the InstanceId format cas-cn-<em>). Uploaded certificates (cas-upload-</em>) are not supported.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cas-cn-68n1mm16****</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        @Override
        public RevokeCertificateRequest build() {
            return new RevokeCertificateRequest(this);
        } 

    } 

}
