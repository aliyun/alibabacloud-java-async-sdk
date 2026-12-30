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
 * {@link DescribeClientCertificateStatusForSerialNumberRequest} extends {@link RequestModel}
 *
 * <p>DescribeClientCertificateStatusForSerialNumberRequest</p>
 */
public class DescribeClientCertificateStatusForSerialNumberRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SerialNumber")
    @com.aliyun.core.annotation.Validation(required = true)
    private String serialNumber;

    private DescribeClientCertificateStatusForSerialNumberRequest(Builder builder) {
        super(builder);
        this.serialNumber = builder.serialNumber;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeClientCertificateStatusForSerialNumberRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return serialNumber
     */
    public String getSerialNumber() {
        return this.serialNumber;
    }

    public static final class Builder extends Request.Builder<DescribeClientCertificateStatusForSerialNumberRequest, Builder> {
        private String serialNumber; 

        private Builder() {
            super();
        } 

        private Builder(DescribeClientCertificateStatusForSerialNumberRequest request) {
            super(request);
            this.serialNumber = request.serialNumber;
        } 

        /**
         * <p>The serial numbers of the client certificates or server certificates to query. Separate multiple certificate serial numbers with commas (,).</p>
         * <blockquote>
         * <p>You can call <a href="https://help.aliyun.com/document_detail/330884.html">ListClientCertificate</a> to query the serial numbers of all client and server certificates.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>b67e53ebcea9b77d65b0c3236646d715****</p>
         */
        public Builder serialNumber(String serialNumber) {
            this.putQueryParameter("SerialNumber", serialNumber);
            this.serialNumber = serialNumber;
            return this;
        }

        @Override
        public DescribeClientCertificateStatusForSerialNumberRequest build() {
            return new DescribeClientCertificateStatusForSerialNumberRequest(this);
        } 

    } 

}
