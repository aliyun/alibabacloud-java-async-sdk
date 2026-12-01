// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sasrasp20240727.models;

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
 * {@link DescribeAttacksRequest} extends {@link RequestModel}
 *
 * <p>DescribeAttacksRequest</p>
 */
public class DescribeAttacksRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AgentType")
    private String agentType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ApplicationId")
    private String applicationId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AttackHostId")
    private String attackHostId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AttackType")
    private String attackType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AttackUrl")
    private String attackUrl;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndTimestamp")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long endTimestamp;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("HandleStatus")
    private Integer handleStatus;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("HandlerType")
    private String handlerType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Hostname")
    private String hostname;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Ip")
    private String ip;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Long pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Long pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Pid")
    private String pid;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RaspType")
    private String raspType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Region")
    private String region;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Remote")
    private String remote;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Severity")
    private String severity;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StartTimestamp")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long startTimestamp;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UnionId")
    private String unionId;

    private DescribeAttacksRequest(Builder builder) {
        super(builder);
        this.agentType = builder.agentType;
        this.applicationId = builder.applicationId;
        this.attackHostId = builder.attackHostId;
        this.attackType = builder.attackType;
        this.attackUrl = builder.attackUrl;
        this.endTimestamp = builder.endTimestamp;
        this.handleStatus = builder.handleStatus;
        this.handlerType = builder.handlerType;
        this.hostname = builder.hostname;
        this.ip = builder.ip;
        this.lang = builder.lang;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.pid = builder.pid;
        this.raspType = builder.raspType;
        this.region = builder.region;
        this.remote = builder.remote;
        this.severity = builder.severity;
        this.startTimestamp = builder.startTimestamp;
        this.unionId = builder.unionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeAttacksRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return agentType
     */
    public String getAgentType() {
        return this.agentType;
    }

    /**
     * @return applicationId
     */
    public String getApplicationId() {
        return this.applicationId;
    }

    /**
     * @return attackHostId
     */
    public String getAttackHostId() {
        return this.attackHostId;
    }

    /**
     * @return attackType
     */
    public String getAttackType() {
        return this.attackType;
    }

    /**
     * @return attackUrl
     */
    public String getAttackUrl() {
        return this.attackUrl;
    }

    /**
     * @return endTimestamp
     */
    public Long getEndTimestamp() {
        return this.endTimestamp;
    }

    /**
     * @return handleStatus
     */
    public Integer getHandleStatus() {
        return this.handleStatus;
    }

    /**
     * @return handlerType
     */
    public String getHandlerType() {
        return this.handlerType;
    }

    /**
     * @return hostname
     */
    public String getHostname() {
        return this.hostname;
    }

    /**
     * @return ip
     */
    public String getIp() {
        return this.ip;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return pageNumber
     */
    public Long getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Long getPageSize() {
        return this.pageSize;
    }

    /**
     * @return pid
     */
    public String getPid() {
        return this.pid;
    }

    /**
     * @return raspType
     */
    public String getRaspType() {
        return this.raspType;
    }

    /**
     * @return region
     */
    public String getRegion() {
        return this.region;
    }

    /**
     * @return remote
     */
    public String getRemote() {
        return this.remote;
    }

    /**
     * @return severity
     */
    public String getSeverity() {
        return this.severity;
    }

    /**
     * @return startTimestamp
     */
    public Long getStartTimestamp() {
        return this.startTimestamp;
    }

    /**
     * @return unionId
     */
    public String getUnionId() {
        return this.unionId;
    }

    public static final class Builder extends Request.Builder<DescribeAttacksRequest, Builder> {
        private String agentType; 
        private String applicationId; 
        private String attackHostId; 
        private String attackType; 
        private String attackUrl; 
        private Long endTimestamp; 
        private Integer handleStatus; 
        private String handlerType; 
        private String hostname; 
        private String ip; 
        private String lang; 
        private Long pageNumber; 
        private Long pageSize; 
        private String pid; 
        private String raspType; 
        private String region; 
        private String remote; 
        private String severity; 
        private Long startTimestamp; 
        private String unionId; 

        private Builder() {
            super();
        } 

        private Builder(DescribeAttacksRequest request) {
            super(request);
            this.agentType = request.agentType;
            this.applicationId = request.applicationId;
            this.attackHostId = request.attackHostId;
            this.attackType = request.attackType;
            this.attackUrl = request.attackUrl;
            this.endTimestamp = request.endTimestamp;
            this.handleStatus = request.handleStatus;
            this.handlerType = request.handlerType;
            this.hostname = request.hostname;
            this.ip = request.ip;
            this.lang = request.lang;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.pid = request.pid;
            this.raspType = request.raspType;
            this.region = request.region;
            this.remote = request.remote;
            this.severity = request.severity;
            this.startTimestamp = request.startTimestamp;
            this.unionId = request.unionId;
        } 

        /**
         * <p>The type of the agent to retrieve. Only sas is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>sas</p>
         */
        public Builder agentType(String agentType) {
            this.putQueryParameter("AgentType", agentType);
            this.agentType = agentType;
            return this;
        }

        /**
         * <p>The application ID.</p>
         * <blockquote>
         * <p>You can call the <a href="~~DescribeSasApplications~~">DescribeSasApplications</a> operation to obtain this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>67e283ee866f097cf07d****</p>
         */
        public Builder applicationId(String applicationId) {
            this.putQueryParameter("ApplicationId", applicationId);
            this.applicationId = applicationId;
            return this;
        }

        /**
         * <p>The ID of the attacked host.</p>
         * 
         * <strong>example:</strong>
         * <p>127.0.0.1</p>
         */
        public Builder attackHostId(String attackHostId) {
            this.putQueryParameter("AttackHostId", attackHostId);
            this.attackHostId = attackHostId;
            return this;
        }

        /**
         * <p>The attack type. Valid values:</p>
         * <ul>
         * <li>file_read: Arbitrary file read.</li>
         * <li>sql: SQL injection.</li>
         * <li>xxe: XML external entity (XXE) injection.</li>
         * <li>ssrf: Malicious outbound connection.</li>
         * <li>rce: Command execute.</li>
         * <li>file: Malicious file read and write.</li>
         * <li>thread_inject: Thread injection.</li>
         * <li>file_upload: Malicious file upload.</li>
         * <li>file_list: Folder traverse.</li>
         * <li>memory_shell: In-memory webshell injection.</li>
         * <li>jni: JNI injection.</li>
         * <li>dns: Malicious DNS query.</li>
         * <li>reflect: Malicious reflection invoke.</li>
         * <li>file_delete: Arbitrary file deletion.</li>
         * <li>jndi: JNDI injection.</li>
         * <li>read_object: Deserialize sequence attack.</li>
         * <li>dangerous_protocol: Dangerous protocol usage.</li>
         * <li>attach: Malicious attach.</li>
         * <li>expression: Expression injection.</li>
         * <li>engine: DPI engine injection.</li>
         * <li>beans: Malicious beans binding.</li>
         * <li>classloader: Malicious class loading.</li>
         * <li>jstl: JSTL arbitrary file inclusion.</li>
         * <li>callable: Callback function execute.</li>
         * <li>unserialize: Deserialize sequence.</li>
         * <li>include: Malicious file inclusion.</li>
         * <li>eval: Arbitrary code execute.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>sql</p>
         */
        public Builder attackType(String attackType) {
            this.putQueryParameter("AttackType", attackType);
            this.attackType = attackType;
            return this;
        }

        /**
         * <p>The request URL.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://aliyun.com">http://aliyun.com</a></p>
         */
        public Builder attackUrl(String attackUrl) {
            this.putQueryParameter("AttackUrl", attackUrl);
            this.attackUrl = attackUrl;
            return this;
        }

        /**
         * <p>The end time. The value is a UNIX timestamp in milliseconds.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1737216000000</p>
         */
        public Builder endTimestamp(Long endTimestamp) {
            this.putQueryParameter("EndTimestamp", endTimestamp);
            this.endTimestamp = endTimestamp;
            return this;
        }

        /**
         * <p>The handling status. Valid values:</p>
         * <ul>
         * <li>0: Unhandled.</li>
         * <li>1: Handled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder handleStatus(Integer handleStatus) {
            this.putQueryParameter("HandleStatus", handleStatus);
            this.handleStatus = handleStatus;
            return this;
        }

        /**
         * <p>The handling method. Valid values:</p>
         * <ul>
         * <li>monitor: Monitor.</li>
         * <li>block: Block.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>block</p>
         */
        public Builder handlerType(String handlerType) {
            this.putQueryParameter("HandlerType", handlerType);
            this.handlerType = handlerType;
            return this;
        }

        /**
         * <p>The hostname.</p>
         * 
         * <strong>example:</strong>
         * <p>lshm-sec-waf-new-38</p>
         */
        public Builder hostname(String hostname) {
            this.putQueryParameter("Hostname", hostname);
            this.hostname = hostname;
            return this;
        }

        /**
         * <p>The IP address in the alert event.</p>
         * 
         * <strong>example:</strong>
         * <p>127.0.0.1</p>
         */
        public Builder ip(String ip) {
            this.putQueryParameter("Ip", ip);
            this.ip = ip;
            return this;
        }

        /**
         * <p>The language type of the request and response messages. Valid values:</p>
         * <ul>
         * <li><strong>zh</strong>: Chinese.</li>
         * <li><strong>en</strong>: English.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder lang(String lang) {
            this.putBodyParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The page number. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        public Builder pageNumber(Long pageNumber) {
            this.putQueryParameter("PageNumber", pageNumber);
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries per page. Default value: 10.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Long pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The process ID.</p>
         * 
         * <strong>example:</strong>
         * <p>10359</p>
         */
        public Builder pid(String pid) {
            this.putQueryParameter("Pid", pid);
            this.pid = pid;
            return this;
        }

        /**
         * <p>The application language. Valid values:</p>
         * <ul>
         * <li>java: Java.</li>
         * <li>php: PHP.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>java</p>
         */
        public Builder raspType(String raspType) {
            this.putQueryParameter("RaspType", raspType);
            this.raspType = raspType;
            return this;
        }

        /**
         * <p>The region. Only cn-hangzhou is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder region(String region) {
            this.putQueryParameter("Region", region);
            this.region = region;
            return this;
        }

        /**
         * <p>The IP address of the attacker.</p>
         * 
         * <strong>example:</strong>
         * <p>127.0.0.1</p>
         */
        public Builder remote(String remote) {
            this.putQueryParameter("Remote", remote);
            this.remote = remote;
            return this;
        }

        /**
         * <p>The severity level of the attack. Valid values:</p>
         * <ul>
         * <li>low: Low.</li>
         * <li>medium: Medium.</li>
         * <li>high: High.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>high</p>
         */
        public Builder severity(String severity) {
            this.putQueryParameter("Severity", severity);
            this.severity = severity;
            return this;
        }

        /**
         * <p>The start time. The value is a UNIX timestamp in milliseconds.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1727281449756</p>
         */
        public Builder startTimestamp(Long startTimestamp) {
            this.putQueryParameter("StartTimestamp", startTimestamp);
            this.startTimestamp = startTimestamp;
            return this;
        }

        /**
         * <p>The unionId (employee ID) of the creator.</p>
         * 
         * <strong>example:</strong>
         * <p>2d14556b77cf1bf7c696e010aaa*****</p>
         */
        public Builder unionId(String unionId) {
            this.putQueryParameter("UnionId", unionId);
            this.unionId = unionId;
            return this;
        }

        @Override
        public DescribeAttacksRequest build() {
            return new DescribeAttacksRequest(this);
        } 

    } 

}
