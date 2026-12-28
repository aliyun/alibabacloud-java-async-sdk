// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link DescribeUuidVulNumClassifyStatisticRequest} extends {@link RequestModel}
 *
 * <p>DescribeUuidVulNumClassifyStatisticRequest</p>
 */
public class DescribeUuidVulNumClassifyStatisticRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ImageVul")
    private Boolean imageVul;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Uuids")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 10240)
    private String uuids;

    private DescribeUuidVulNumClassifyStatisticRequest(Builder builder) {
        super(builder);
        this.imageVul = builder.imageVul;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.uuids = builder.uuids;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeUuidVulNumClassifyStatisticRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return imageVul
     */
    public Boolean getImageVul() {
        return this.imageVul;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return uuids
     */
    public String getUuids() {
        return this.uuids;
    }

    public static final class Builder extends Request.Builder<DescribeUuidVulNumClassifyStatisticRequest, Builder> {
        private Boolean imageVul; 
        private Long resourceDirectoryAccountId; 
        private String uuids; 

        private Builder() {
            super();
        } 

        private Builder(DescribeUuidVulNumClassifyStatisticRequest request) {
            super(request);
            this.imageVul = request.imageVul;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.uuids = request.uuids;
        } 

        /**
         * <p>Specifies whether to query the statistics of image vulnerabilities. Valid values:</p>
         * <ul>
         * <li>true: The Uuids parameter specifies image IDs.</li>
         * <li>false: The Uuids parameter specifies server UUIDs.
         * Default value: false.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder imageVul(Boolean imageVul) {
            this.putQueryParameter("ImageVul", imageVul);
            this.imageVul = imageVul;
            return this;
        }

        /**
         * <p>The ID of the member accounts in the resource folder, which is an Alibaba Cloud account.</p>
         * <blockquote>
         * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain the value of this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>127608589417****</p>
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        /**
         * <p>The unique identifiers of the assets. If ImageVul is set to false, specify the UUIDs of the servers. If ImageVul is set to true, specify the image IDs. Separate multiple values with commas (,).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>391abd09184cbd3743d7f5ec125d****,
         * e6aeb2a5b6004479398b0bcd1160****</p>
         */
        public Builder uuids(String uuids) {
            this.putQueryParameter("Uuids", uuids);
            this.uuids = uuids;
            return this;
        }

        @Override
        public DescribeUuidVulNumClassifyStatisticRequest build() {
            return new DescribeUuidVulNumClassifyStatisticRequest(this);
        } 

    } 

}
