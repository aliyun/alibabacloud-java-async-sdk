// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.esa20240910.models;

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
 * {@link CheckSiteProjectNameRequest} extends {@link RequestModel}
 *
 * <p>CheckSiteProjectNameRequest</p>
 */
public class CheckSiteProjectNameRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProjectName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String projectName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SiteId")
    private Long siteId;

    private CheckSiteProjectNameRequest(Builder builder) {
        super(builder);
        this.projectName = builder.projectName;
        this.siteId = builder.siteId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CheckSiteProjectNameRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return projectName
     */
    public String getProjectName() {
        return this.projectName;
    }

    /**
     * @return siteId
     */
    public Long getSiteId() {
        return this.siteId;
    }

    public static final class Builder extends Request.Builder<CheckSiteProjectNameRequest, Builder> {
        private String projectName; 
        private Long siteId; 

        private Builder() {
            super();
        } 

        private Builder(CheckSiteProjectNameRequest request) {
            super(request);
            this.projectName = request.projectName;
            this.siteId = request.siteId;
        } 

        /**
         * <p>The project name of the real-time log task. The name can contain only hyphens and cannot contain underscores. For the length range and naming rules, see examples such as &quot;ali-dcdn-log-56&quot;.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ali-dcdn-log-56</p>
         */
        public Builder projectName(String projectName) {
            this.putQueryParameter("ProjectName", projectName);
            this.projectName = projectName;
            return this;
        }

        /**
         * <p>The site ID. You can obtain the site ID by calling the <a href="https://help.aliyun.com/document_detail/2850189.html">ListSites</a> operation. You must specify this parameter when checking the project name of a real-time log task. If this parameter is not specified, the API returns an InvalidParameter(400) error.</p>
         * 
         * <strong>example:</strong>
         * <p>12312312213212</p>
         */
        public Builder siteId(Long siteId) {
            this.putQueryParameter("SiteId", siteId);
            this.siteId = siteId;
            return this;
        }

        @Override
        public CheckSiteProjectNameRequest build() {
            return new CheckSiteProjectNameRequest(this);
        } 

    } 

}
