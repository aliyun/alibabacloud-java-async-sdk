// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cas20200630.models;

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
 * {@link UploadPcaCertToCasRequest} extends {@link RequestModel}
 *
 * <p>UploadPcaCertToCasRequest</p>
 */
public class UploadPcaCertToCasRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Ids")
    @com.aliyun.core.annotation.Validation(required = true)
    private String ids;

    private UploadPcaCertToCasRequest(Builder builder) {
        super(builder);
        this.ids = builder.ids;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UploadPcaCertToCasRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return ids
     */
    public String getIds() {
        return this.ids;
    }

    public static final class Builder extends Request.Builder<UploadPcaCertToCasRequest, Builder> {
        private String ids; 

        private Builder() {
            super();
        } 

        private Builder(UploadPcaCertToCasRequest request) {
            super(request);
            this.ids = request.ids;
        } 

        /**
         * <p>The primary key identity list to be synchronized to Certificate Service. Separate multiple IDs with commas (,).</p>
         * <p>Prerequisites: The values of Ids must be obtained by calling the ListClientCertificate operation. Use the Id field (integer/int64, the primary key ID of the certificate) in the CertificateList parameter of the response.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>59425,59426</p>
         */
        public Builder ids(String ids) {
            this.putQueryParameter("Ids", ids);
            this.ids = ids;
            return this;
        }

        @Override
        public UploadPcaCertToCasRequest build() {
            return new UploadPcaCertToCasRequest(this);
        } 

    } 

}
