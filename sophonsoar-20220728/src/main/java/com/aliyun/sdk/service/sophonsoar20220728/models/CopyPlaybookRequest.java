// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sophonsoar20220728.models;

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
 * {@link CopyPlaybookRequest} extends {@link RequestModel}
 *
 * <p>CopyPlaybookRequest</p>
 */
public class CopyPlaybookRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DisplayName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String displayName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ReleaseVersion")
    private String releaseVersion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RoleFor")
    private Long roleFor;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RoleType")
    private String roleType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SourcePlaybookUuid")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sourcePlaybookUuid;

    private CopyPlaybookRequest(Builder builder) {
        super(builder);
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.lang = builder.lang;
        this.releaseVersion = builder.releaseVersion;
        this.roleFor = builder.roleFor;
        this.roleType = builder.roleType;
        this.sourcePlaybookUuid = builder.sourcePlaybookUuid;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CopyPlaybookRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return displayName
     */
    public String getDisplayName() {
        return this.displayName;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return releaseVersion
     */
    public String getReleaseVersion() {
        return this.releaseVersion;
    }

    /**
     * @return roleFor
     */
    public Long getRoleFor() {
        return this.roleFor;
    }

    /**
     * @return roleType
     */
    public String getRoleType() {
        return this.roleType;
    }

    /**
     * @return sourcePlaybookUuid
     */
    public String getSourcePlaybookUuid() {
        return this.sourcePlaybookUuid;
    }

    public static final class Builder extends Request.Builder<CopyPlaybookRequest, Builder> {
        private String description; 
        private String displayName; 
        private String lang; 
        private String releaseVersion; 
        private Long roleFor; 
        private String roleType; 
        private String sourcePlaybookUuid; 

        private Builder() {
            super();
        } 

        private Builder(CopyPlaybookRequest request) {
            super(request);
            this.description = request.description;
            this.displayName = request.displayName;
            this.lang = request.lang;
            this.releaseVersion = request.releaseVersion;
            this.roleFor = request.roleFor;
            this.roleType = request.roleType;
            this.sourcePlaybookUuid = request.sourcePlaybookUuid;
        } 

        /**
         * <p>The description of the playbook.</p>
         * 
         * <strong>example:</strong>
         * <p>playbook description</p>
         */
        public Builder description(String description) {
            this.putBodyParameter("Description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The display name of the playbook.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>playbook_xxx</p>
         */
        public Builder displayName(String displayName) {
            this.putBodyParameter("DisplayName", displayName);
            this.displayName = displayName;
            return this;
        }

        /**
         * <p>The language type for the request and response messages. Valid values:</p>
         * <ul>
         * <li><p><strong>zh</strong> (default): Chinese.</p>
         * </li>
         * <li><p><strong>en</strong>: English.</p>
         * </li>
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
         * <p>The release version of the playbook to copy. Default value: 0. Valid values:</p>
         * <ul>
         * <li><p>-1: the version currently being edited.</p>
         * </li>
         * <li><p>0: the latest published version of the playbook.
         * When SourcePlaybookUuid points to a preset-type playbook (which you can verify by checking the OwnType field returned by DescribePlaybooks), use ReleaseVersion=0. Preset playbooks do not have editable draft versions. Setting ReleaseVersion=-1 causes the request to fail.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder releaseVersion(String releaseVersion) {
            this.putBodyParameter("ReleaseVersion", releaseVersion);
            this.releaseVersion = releaseVersion;
            return this;
        }

        /**
         * <p>The user ID of the member to which the administrator switches the view.</p>
         * 
         * <strong>example:</strong>
         * <p>137602*****718726</p>
         */
        public Builder roleFor(Long roleFor) {
            this.putQueryParameter("RoleFor", roleFor);
            this.roleFor = roleFor;
            return this;
        }

        /**
         * <p>The view type. Valid values:</p>
         * <ul>
         * <li><p><strong>0</strong> (default): the current account view.</p>
         * </li>
         * <li><p><strong>1</strong>: the global account view.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder roleType(String roleType) {
            this.putQueryParameter("RoleType", roleType);
            this.roleType = roleType;
            return this;
        }

        /**
         * <p>The UUID of the playbook to copy.</p>
         * <blockquote>
         * <p>You can call the <a href="https://help.aliyun.com/document_detail/3000306.html">DescribePlaybooks</a> operation to obtain this parameter.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>94bc318c-<strong><strong>-4cba-</strong></strong>-801ccb0d739f</p>
         */
        public Builder sourcePlaybookUuid(String sourcePlaybookUuid) {
            this.putBodyParameter("SourcePlaybookUuid", sourcePlaybookUuid);
            this.sourcePlaybookUuid = sourcePlaybookUuid;
            return this;
        }

        @Override
        public CopyPlaybookRequest build() {
            return new CopyPlaybookRequest(this);
        } 

    } 

}
