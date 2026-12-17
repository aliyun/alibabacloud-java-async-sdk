// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.vod20170321.models;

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
 * {@link DescribeVodDomainCertificateInfoRequest} extends {@link RequestModel}
 *
 * <p>DescribeVodDomainCertificateInfoRequest</p>
 */
public class DescribeVodDomainCertificateInfoRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DomainName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String domainName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("HeraApiAutoVersion")
    private String heraApiAutoVersion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerId")
    private Long ownerId;

    private DescribeVodDomainCertificateInfoRequest(Builder builder) {
        super(builder);
        this.domainName = builder.domainName;
        this.heraApiAutoVersion = builder.heraApiAutoVersion;
        this.ownerId = builder.ownerId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeVodDomainCertificateInfoRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return domainName
     */
    public String getDomainName() {
        return this.domainName;
    }

    /**
     * @return heraApiAutoVersion
     */
    public String getHeraApiAutoVersion() {
        return this.heraApiAutoVersion;
    }

    /**
     * @return ownerId
     */
    public Long getOwnerId() {
        return this.ownerId;
    }

    public static final class Builder extends Request.Builder<DescribeVodDomainCertificateInfoRequest, Builder> {
        private String domainName; 
        private String heraApiAutoVersion; 
        private Long ownerId; 

        private Builder() {
            super();
        } 

        private Builder(DescribeVodDomainCertificateInfoRequest request) {
            super(request);
            this.domainName = request.domainName;
            this.heraApiAutoVersion = request.heraApiAutoVersion;
            this.ownerId = request.ownerId;
        } 

        /**
         * <p>The accelerated domain name for ApsaraVideo VOD.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example.com</p>
         */
        public Builder domainName(String domainName) {
            this.putQueryParameter("DomainName", domainName);
            this.domainName = domainName;
            return this;
        }

        /**
         * <p>The internal version control parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>15682584300</p>
         */
        public Builder heraApiAutoVersion(String heraApiAutoVersion) {
            this.putQueryParameter("HeraApiAutoVersion", heraApiAutoVersion);
            this.heraApiAutoVersion = heraApiAutoVersion;
            return this;
        }

        /**
         * OwnerId.
         */
        public Builder ownerId(Long ownerId) {
            this.putQueryParameter("OwnerId", ownerId);
            this.ownerId = ownerId;
            return this;
        }

        @Override
        public DescribeVodDomainCertificateInfoRequest build() {
            return new DescribeVodDomainCertificateInfoRequest(this);
        } 

    } 

}
