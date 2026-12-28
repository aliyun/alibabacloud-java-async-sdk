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
 * {@link ListUnknownThreatDetectEventRequest} extends {@link RequestModel}
 *
 * <p>ListUnknownThreatDetectEventRequest</p>
 */
public class ListUnknownThreatDetectEventRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AnalyzeResult")
    private String analyzeResult;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CurrentPage")
    private Integer currentPage;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("HashKey")
    private String hashKey;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ParentProcessPath")
    private String parentProcessPath;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProcessPath")
    private String processPath;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Remark")
    private String remark;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Status")
    private Integer status;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Uuid")
    private String uuid;

    private ListUnknownThreatDetectEventRequest(Builder builder) {
        super(builder);
        this.analyzeResult = builder.analyzeResult;
        this.currentPage = builder.currentPage;
        this.hashKey = builder.hashKey;
        this.lang = builder.lang;
        this.pageSize = builder.pageSize;
        this.parentProcessPath = builder.parentProcessPath;
        this.processPath = builder.processPath;
        this.remark = builder.remark;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.status = builder.status;
        this.uuid = builder.uuid;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListUnknownThreatDetectEventRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return analyzeResult
     */
    public String getAnalyzeResult() {
        return this.analyzeResult;
    }

    /**
     * @return currentPage
     */
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    /**
     * @return hashKey
     */
    public String getHashKey() {
        return this.hashKey;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return parentProcessPath
     */
    public String getParentProcessPath() {
        return this.parentProcessPath;
    }

    /**
     * @return processPath
     */
    public String getProcessPath() {
        return this.processPath;
    }

    /**
     * @return remark
     */
    public String getRemark() {
        return this.remark;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return status
     */
    public Integer getStatus() {
        return this.status;
    }

    /**
     * @return uuid
     */
    public String getUuid() {
        return this.uuid;
    }

    public static final class Builder extends Request.Builder<ListUnknownThreatDetectEventRequest, Builder> {
        private String analyzeResult; 
        private Integer currentPage; 
        private String hashKey; 
        private String lang; 
        private Integer pageSize; 
        private String parentProcessPath; 
        private String processPath; 
        private String remark; 
        private Long resourceDirectoryAccountId; 
        private Integer status; 
        private String uuid; 

        private Builder() {
            super();
        } 

        private Builder(ListUnknownThreatDetectEventRequest request) {
            super(request);
            this.analyzeResult = request.analyzeResult;
            this.currentPage = request.currentPage;
            this.hashKey = request.hashKey;
            this.lang = request.lang;
            this.pageSize = request.pageSize;
            this.parentProcessPath = request.parentProcessPath;
            this.processPath = request.processPath;
            this.remark = request.remark;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.status = request.status;
            this.uuid = request.uuid;
        } 

        /**
         * <p>The analysis result. Valid values:</p>
         * <ul>
         * <li><strong>black</strong>: Abnormal process.</li>
         * <li><strong>white</strong>: Normal process.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>white</p>
         */
        public Builder analyzeResult(String analyzeResult) {
            this.putQueryParameter("AnalyzeResult", analyzeResult);
            this.analyzeResult = analyzeResult;
            return this;
        }

        /**
         * <p>The page number of the current page for paging in a paged query.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder currentPage(Integer currentPage) {
            this.putQueryParameter("CurrentPage", currentPage);
            this.currentPage = currentPage;
            return this;
        }

        /**
         * <p>The unique identifier of the file.</p>
         * 
         * <strong>example:</strong>
         * <p>0a212417e65c26ff133cfff28f6c****</p>
         */
        public Builder hashKey(String hashKey) {
            this.putQueryParameter("HashKey", hashKey);
            this.hashKey = hashKey;
            return this;
        }

        /**
         * <p>The language of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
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
         * <p>The maximum number of entries to return on each page for paging in a paged query.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The path of the parent process.</p>
         * 
         * <strong>example:</strong>
         * <p>/bin/bash</p>
         */
        public Builder parentProcessPath(String parentProcessPath) {
            this.putQueryParameter("ParentProcessPath", parentProcessPath);
            this.parentProcessPath = parentProcessPath;
            return this;
        }

        /**
         * <p>The path of the process.</p>
         * 
         * <strong>example:</strong>
         * <p>/test</p>
         */
        public Builder processPath(String processPath) {
            this.putQueryParameter("ProcessPath", processPath);
            this.processPath = processPath;
            return this;
        }

        /**
         * <p>Filters alerts by instance name or IP address.</p>
         * 
         * <strong>example:</strong>
         * <p>10.167.XX.XX</p>
         */
        public Builder remark(String remark) {
            this.putQueryParameter("Remark", remark);
            this.remark = remark;
            return this;
        }

        /**
         * <p>The ID of the member accounts in the resource folder. The member accounts are Alibaba Cloud accounts.</p>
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
         * <p>The status of the event. Valid values:</p>
         * <ul>
         * <li><strong>1</strong>: Unhandled.</li>
         * <li><strong>2</strong>: Blocked.</li>
         * <li><strong>3</strong>: Ignored.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder status(Integer status) {
            this.putQueryParameter("Status", status);
            this.status = status;
            return this;
        }

        /**
         * <p>The UUID of the server to query.</p>
         * 
         * <strong>example:</strong>
         * <p>18b7336e-d469-473b-af83-8e5420f9****</p>
         */
        public Builder uuid(String uuid) {
            this.putQueryParameter("Uuid", uuid);
            this.uuid = uuid;
            return this;
        }

        @Override
        public ListUnknownThreatDetectEventRequest build() {
            return new ListUnknownThreatDetectEventRequest(this);
        } 

    } 

}
