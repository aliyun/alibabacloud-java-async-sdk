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
 * {@link DescribeImageBaselineDetailRequest} extends {@link RequestModel}
 *
 * <p>DescribeImageBaselineDetailRequest</p>
 */
public class DescribeImageBaselineDetailRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BaselineItemKey")
    private String baselineItemKey;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ImageUuid")
    private String imageUuid;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    private DescribeImageBaselineDetailRequest(Builder builder) {
        super(builder);
        this.baselineItemKey = builder.baselineItemKey;
        this.imageUuid = builder.imageUuid;
        this.lang = builder.lang;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeImageBaselineDetailRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return baselineItemKey
     */
    public String getBaselineItemKey() {
        return this.baselineItemKey;
    }

    /**
     * @return imageUuid
     */
    public String getImageUuid() {
        return this.imageUuid;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public static final class Builder extends Request.Builder<DescribeImageBaselineDetailRequest, Builder> {
        private String baselineItemKey; 
        private String imageUuid; 
        private String lang; 
        private Long resourceDirectoryAccountId; 

        private Builder() {
            super();
        } 

        private Builder(DescribeImageBaselineDetailRequest request) {
            super(request);
            this.baselineItemKey = request.baselineItemKey;
            this.imageUuid = request.imageUuid;
            this.lang = request.lang;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
        } 

        /**
         * <p>The key of the baseline sub-item.</p>
         * <blockquote>
         * <p>You can call the <a href="~~DescribeImageBaselineItemList~~">DescribeImageBaselineItemList</a> operation to obtain this parameter from the BaselineItemInfos[].BaselineItemKey parameter in the response.
         * This parameter is required. If this parameter is not specified, the API returns HTTP 400 and the error code -101.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>Values include but are not limited to: ak_leak, duplicate_uid, duplicate_pwd_hash, and non_pwd_user</p>
         */
        public Builder baselineItemKey(String baselineItemKey) {
            this.putQueryParameter("BaselineItemKey", baselineItemKey);
            this.baselineItemKey = baselineItemKey;
            return this;
        }

        /**
         * <p>The UUID of the image.</p>
         * 
         * <strong>example:</strong>
         * <p>06293273b67d19516cfcc712194f****</p>
         */
        public Builder imageUuid(String imageUuid) {
            this.putQueryParameter("ImageUuid", imageUuid);
            this.imageUuid = imageUuid;
            return this;
        }

        /**
         * <p>Specifies the language of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
         * <ul>
         * <li><strong>zh</strong>: Chinese.</li>
         * <li><strong>en</strong>: English.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
         * <blockquote>
         * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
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

        @Override
        public DescribeImageBaselineDetailRequest build() {
            return new DescribeImageBaselineDetailRequest(this);
        } 

    } 

}
